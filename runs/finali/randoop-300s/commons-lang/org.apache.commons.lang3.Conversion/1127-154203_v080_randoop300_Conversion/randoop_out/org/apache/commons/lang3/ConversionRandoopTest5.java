package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ConversionRandoopTest5 {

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
    public void test02501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02501");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = new byte[] {};
        short short6 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray1, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray1, 0, 2, (int) ' ', 52);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, 4, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID16 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray1, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
    }

    @Test
    public void test02502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02502");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray10, 0, (int) (short) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray30);
        byte byte36 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray30, (int) '1', (byte) 0, 2, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char38 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray30, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 11 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '8' + "'", char27 == '8');
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
        org.junit.Assert.assertTrue("'" + byte36 + "' != '" + (byte) 0 + "'", byte36 == (byte) 0);
    }

    @Test
    public void test02503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02503");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h2300000000000", (int) '5', (short) (byte) 10, 53, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02504");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h2300000000000", (int) (short) 10, (short) 257, 48, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02505");
        byte[] byteArray1 = new byte[] { (byte) -1 };
        long long6 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray1, 35, 0L, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID8 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray1, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -1 });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
    }

    @Test
    public void test02506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02506");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int37 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray32, (int) (short) 1, 53, 10, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02507");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray4, 0, (int) (short) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 10, 0L, 52, (int) (byte) -1);
        int int22 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, 11, 4, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long27 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, 5, 35L, (-1), 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 5 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 0L + "'", long17 == 0L);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 4 + "'", int22 == 4);
    }

    @Test
    public void test02508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02508");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) (short) 100, byteArray28, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray((long) '8', (int) '6', byteArray34, 6, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02509");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.longToBinary(0L, (int) '1', booleanArray2, 2, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot store to byte/boolean array because \"dst\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02510");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, 50, "h2300000000000", (int) (byte) 100, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02511");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, (int) '#', "h500000000000", (int) 'a', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02512");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("h0000000000", 100, (long) (byte) 100, (int) '#', 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
    }

    @Test
    public void test02513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02513");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            short short33 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray10, 98, (short) (byte) 100, 5, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 98 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
    }

    @Test
    public void test02514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02514");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h500000000000", 32, (byte) -1, 1, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02515");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray5, (-1), (int) (short) -1);
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray5, (int) '8', 0);
        long long26 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, (int) '8', (long) 50, 11, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long31 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 100, (long) (short) 0, 53, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 100L + "'", long18 == 100L);
        org.junit.Assert.assertNotNull(intArray21);
        org.junit.Assert.assertArrayEquals(intArray21, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 50L + "'", long26 == 50L);
    }

    @Test
    public void test02516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02516");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, (int) 'b', "3", (int) (short) 0, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02517");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        int int28 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (-1), (int) '4', 4, (int) (short) -1);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 53 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 52 + "'", int28 == 52);
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
    }

    @Test
    public void test02518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02518");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(0L, (int) '#', "", (int) '6', 4);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 54 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02519");
        short[] shortArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray5 = org.apache.commons.lang3.Conversion.intToShortArray(10, 98, shortArray2, (int) '0', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02520");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.intToByteArray(11, (int) (short) -1, byteArray26, (int) 'a', 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02521");
        byte[] byteArray16 = new byte[] { (byte) 10, (byte) 0 };
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray16, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray16, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray24, (int) '2', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray24, (int) 'a', (int) (byte) 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray30, 13, (int) (short) -1);
        int int38 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray30, 0, (int) ' ', 97, 0);
        byte[] byteArray41 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray30, 97, (-1));
        byte[] byteArray44 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray41, (int) (byte) -1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray47 = org.apache.commons.lang3.Conversion.intToByteArray((int) '4', 4, byteArray41, (-1), (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 32 + "'", int38 == 32);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02522");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 257, (int) 'a', "3", 2, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02523");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigit(6);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '6' + "'", char1 == '6');
    }

    @Test
    public void test02524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02524");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray10, (int) '1', 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 13, 4, booleanArray10, 0, (int) (byte) -1);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32, (int) (short) 0);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32, 4);
        java.lang.Class<?> wildcardClass37 = booleanArray32.getClass();
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '2' + "'", char29 == '2');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '2' + "'", char34 == '2');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
        org.junit.Assert.assertNotNull(wildcardClass37);
    }

    @Test
    public void test02525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02525");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray31, (-1), (int) (byte) 0);
        char char36 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray31, 0);
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray31);
        boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.shortToBinary((short) 100, (int) (byte) 10, booleanArray31, 8, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short45 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray31, (int) '2', (short) 10, 52, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertNotNull(booleanArray40);
        assertBooleanArrayEquals(booleanArray40, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02526");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, (int) '6', "h5000000000", (int) '4', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02527");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = new byte[] {};
        short short6 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray1, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray1, 0, 2, (int) ' ', 52);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray14 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, (int) (short) -1, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
    }

    @Test
    public void test02528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02528");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, (int) '#', "h5000000000", 2, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02529");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary(11, (int) '4', booleanArray7, 48, (int) (byte) 0);
        short short19 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray14, 98, (short) 0, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.longToBinary(0L, 8, booleanArray14, (int) '4', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + short19 + "' != '" + (short) 0 + "'", short19 == (short) 0);
    }

    @Test
    public void test02530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02530");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("h2300000000000", 32, 53L, (int) (short) 1, 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 53L + "'", long5 == 53L);
    }

    @Test
    public void test02531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02531");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) (byte) 0, booleanArray8, (int) ' ', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
    }

    @Test
    public void test02532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02532");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (byte) 1, booleanArray5, 5, (-1));
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.longToBinary(17L, 10487362, booleanArray9, 50, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
    }

    @Test
    public void test02533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02533");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray10, (int) '1', 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 13, 4, booleanArray10, 0, (int) (byte) -1);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
        // The following exception was thrown during execution in test generation
        try {
            int int38 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray32, 1, (int) '0', (int) '5', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '2' + "'", char29 == '2');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '2' + "'", char33 == '2');
    }

    @Test
    public void test02534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02534");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 32, booleanArray10, 98, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) '8', 0, booleanArray10, 10, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02535");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, (int) 'a', "", (int) (byte) 0, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02536");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray25);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray25, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '1' + "'", char26 == '1');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
    }

    @Test
    public void test02537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02537");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) (short) -1, byteArray26, 8, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 1, byteArray29, 5, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02538");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('d');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.intToBinary(13, (int) 'b', booleanArray3, (int) 'd', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
    }

    @Test
    public void test02539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02539");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        short[] shortArray26 = org.apache.commons.lang3.Conversion.intToShortArray(32, (int) '2', shortArray12, (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int31 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray26, (int) (byte) 1, (int) (short) 0, (int) (short) 10, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 10L + "'", long20 == 10L);
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray26);
        org.junit.Assert.assertArrayEquals(shortArray26, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02540");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) -1, (int) '4', "", (int) (byte) -1, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test02541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02541");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, (int) (byte) 10, "h2300000000000", 11, (int) (byte) -1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h2300000000000" + "'", str5, "h2300000000000");
    }

    @Test
    public void test02542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02542");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray29);
        // The following exception was thrown during execution in test generation
        try {
            long long39 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray29, (int) (short) 1, (long) '5', 6, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '2' + "'", char33 == '2');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '4' + "'", char34 == '4');
    }

    @Test
    public void test02543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02543");
        short[] shortArray13 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray13, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray13, (int) 'd', (int) (short) 0);
        int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray21, (int) '5', (int) '0', 10487362, 0);
        short[] shortArray29 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, (int) (short) 1, shortArray21, (int) '6', 0);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.longToShortArray((long) 0, 11, shortArray29, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray(0, 98, shortArray29, (int) (short) 257, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 1L + "'", long18 == 1L);
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 48 + "'", int26 == 48);
        org.junit.Assert.assertNotNull(shortArray29);
        org.junit.Assert.assertArrayEquals(shortArray29, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray32);
        org.junit.Assert.assertArrayEquals(shortArray32, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
    }

    @Test
    public void test02544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02544");
        int[] intArray9 = new int[] { (short) 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray9, (-1), (int) (short) -1);
        long long22 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray9, (int) '8', 0);
        long long30 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) '8', (long) 50, 11, (int) (byte) -1);
        int[] intArray33 = org.apache.commons.lang3.Conversion.longToIntArray((long) 100, 0, intArray9, (int) '4', 0);
        int[] intArray36 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, 35, intArray33, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray33, (int) '2', 35L, (int) (byte) 1, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10L + "'", long14 == 10L);
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 100L + "'", long22 == 100L);
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertArrayEquals(intArray25, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long30 + "' != '" + 50L + "'", long30 == 50L);
        org.junit.Assert.assertNotNull(intArray33);
        org.junit.Assert.assertArrayEquals(intArray33, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray36);
        org.junit.Assert.assertArrayEquals(intArray36, new int[] { 100 });
    }

    @Test
    public void test02545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02545");
        int[] intArray3 = new int[] { (short) 100 };
        long long8 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray3, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray3, (-1), (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) '1', (long) 'd', (int) (byte) 0, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 100 });
    }

    @Test
    public void test02546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02546");
        java.util.UUID uUID0 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray21, (int) 'a', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray27, 13, (int) (short) -1);
        int int35 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray27, 0, (int) ' ', 97, 0);
        byte[] byteArray38 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray27, 97, (-1));
        int int43 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray27, 97, (int) (byte) 100, 1, (int) (short) -1);
        int int48 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray27, 52, 52, 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray51 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray27, (int) (short) 100, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 32 + "'", int35 == 32);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 100 + "'", int43 == 100);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 52 + "'", int48 == 52);
    }

    @Test
    public void test02547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02547");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('0');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.intToBinary((-1), 4, booleanArray5, (int) '8', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (byte) 1, booleanArray5, (int) '1', 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, false, false, false });
    }

    @Test
    public void test02548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02548");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=53");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
    }

    @Test
    public void test02549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02549");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray0, (int) (short) 100, (int) (byte) 10, 1, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02550");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray7, 0, (int) (short) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray7, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray18, 50, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID23 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray21, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02551");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(50, (-1), byteArray16, 98, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray22 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, 0, byteArray19, 11, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02552");
        short[] shortArray2 = new short[] {};
        int int7 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray2, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray10 = org.apache.commons.lang3.Conversion.intToShortArray(98, 6, shortArray2, 2, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] {});
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
    }

    @Test
    public void test02553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02553");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) 100, (int) (byte) 0, "", 10, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02554");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray10, 5, (int) (short) 1);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (byte) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char34 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.longToBinary(17L, 11, booleanArray10, (int) 'b', (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 98 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '1' + "'", char29 == '1');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '4' + "'", char32 == '4');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '1' + "'", char34 == '1');
    }

    @Test
    public void test02555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02555");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h2300000000000", 1, 53, 32, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02556");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(4, (int) '4', "h0000000000", (int) '#', (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02557");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(50L, 50, byteArray4, 35, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) -1 + "'", short9 == (short) -1);
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 0 + "'", short14 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
    }

    @Test
    public void test02558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02558");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray25, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '1' + "'", char26 == '1');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '1' + "'", char27 == '1');
    }

    @Test
    public void test02559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02559");
        short[] shortArray10 = new short[] {};
        int int15 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray10, (int) (short) 1, (int) (byte) 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray18, (int) (short) 100, 0);
        int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray21, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray29 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray21, 1, (int) (byte) 0);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray29, (int) '0', (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray35 = org.apache.commons.lang3.Conversion.longToShortArray((long) 50, 4, shortArray29, (int) (short) 1, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 100 + "'", int15 == 100);
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] {});
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] {});
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 97 + "'", int26 == 97);
        org.junit.Assert.assertNotNull(shortArray29);
        org.junit.Assert.assertArrayEquals(shortArray29, new short[] {});
        org.junit.Assert.assertNotNull(shortArray32);
        org.junit.Assert.assertArrayEquals(shortArray32, new short[] {});
    }

    @Test
    public void test02560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02560");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, (int) '6', "3", 50, (int) (byte) 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "3" + "'", str5, "3");
    }

    @Test
    public void test02561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02561");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h500000000000", 0, (short) 0, 32, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02562");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h0000000000", (int) (short) 100, (short) (byte) 100, (int) 'd', 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02563");
        boolean[] booleanArray1 = new boolean[] { true };
        // The following exception was thrown during execution in test generation
        try {
            char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true });
    }

    @Test
    public void test02564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02564");
        short[] shortArray12 = new short[] {};
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray12, (int) (short) 1, (int) (byte) 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray20, (int) (short) 100, 0);
        int int28 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray23, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray23, 1, (int) (byte) 0);
        short[] shortArray34 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray31, (int) '0', (int) (short) -1);
        short[] shortArray37 = org.apache.commons.lang3.Conversion.intToShortArray(97, 53, shortArray34, (int) (short) 1, 0);
        long long42 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray37, (int) (byte) 10, (long) 10487362, (int) (short) 10, (int) (byte) 0);
        long long47 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray37, (int) (byte) 0, 17L, (int) '0', (-1));
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray50 = org.apache.commons.lang3.Conversion.longToShortArray((long) (short) 10, 97, shortArray37, 0, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 100 + "'", int17 == 100);
        org.junit.Assert.assertNotNull(shortArray20);
        org.junit.Assert.assertArrayEquals(shortArray20, new short[] {});
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] {});
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 97 + "'", int28 == 97);
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] {});
        org.junit.Assert.assertNotNull(shortArray34);
        org.junit.Assert.assertArrayEquals(shortArray34, new short[] {});
        org.junit.Assert.assertNotNull(shortArray37);
        org.junit.Assert.assertArrayEquals(shortArray37, new short[] {});
        org.junit.Assert.assertTrue("'" + long42 + "' != '" + 10487362L + "'", long42 == 10487362L);
        org.junit.Assert.assertTrue("'" + long47 + "' != '" + 17L + "'", long47 == 17L);
    }

    @Test
    public void test02565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02565");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray28, (int) ' ', 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.longToByteArray((long) '1', 35, byteArray31, (int) '5', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray(98L, (int) (short) 1, byteArray34, (int) '4', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02566");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('1');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            long long8 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, (int) (byte) 1, (long) (short) 100, 11, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 4 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '8' + "'", char2 == '8');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '1' + "'", char3 == '1');
    }

    @Test
    public void test02567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02567");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray(6L, (int) (byte) 1, intArray8, 11, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { 53 });
    }

    @Test
    public void test02568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02568");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, (int) ' ', "h5000000000", 35, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02569");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long35 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) '4', 6L, 97, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '2' + "'", char30 == '2');
    }

    @Test
    public void test02570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02570");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID3 = null;
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID3, byteArray6, (int) '1', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray6, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray6, (int) '8', (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02571");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray29, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray((long) 11, (int) (short) 0, byteArray29, (-1), (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 100L + "'", long34 == 100L);
    }

    @Test
    public void test02572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02572");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray0, 1, 32L, 1, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02573");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("h0000000000", 53, 53, (int) 'd', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 53 + "'", int5 == 53);
    }

    @Test
    public void test02574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02574");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -1, (int) '6', "", (int) (short) -1, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02575");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", 6, (int) '1', (int) '5', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02576");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 8, intArray8, 32, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { 53 });
    }

    @Test
    public void test02577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02577");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 1, 32, shortArray15, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray(0, (int) ' ', shortArray18, 52, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02578");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(2, (int) (byte) 10, "h2300000000000", 0, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02579");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) '#', 10487362, byteArray18, 0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02580");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("hi!", 8, (int) '0', 50, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02581");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray5, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -1, (int) (short) 257, booleanArray8, 48, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
    }

    @Test
    public void test02582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02582");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, (int) (short) 1, "h0000000000", (int) (byte) 100, (int) (short) -1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h0000000000" + "'", str5, "h0000000000");
    }

    @Test
    public void test02583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02583");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 1, 98, "h0000000000", 97, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02584");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        int int34 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray26, 0, (int) ' ', 97, 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray26, 97, (-1));
        long long42 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray26, (int) (short) -1, (long) 8, 8, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int47 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray26, (int) 'b', 100, 2, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 32 + "'", int34 == 32);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long42 + "' != '" + 8L + "'", long42 == 8L);
    }

    @Test
    public void test02585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02585");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(6, 98, "", (int) (byte) 100, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02586");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h500000000000", (int) '5', (short) (byte) 100, (int) (short) 0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02587");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray11, 100, 0);
        int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', 52, intArray11, 10487362, 0);
        long long30 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 0, (long) '1', 4, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            long long35 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (-1), 50L, 4, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 0L + "'", long16 == 0L);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray22);
        org.junit.Assert.assertArrayEquals(intArray22, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertArrayEquals(intArray25, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long30 + "' != '" + 1553L + "'", long30 == 1553L);
    }

    @Test
    public void test02588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02588");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        byte byte20 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.longToBinary((long) 98, 10487362, booleanArray8, (int) 'd', 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '0' + "'", char15 == '0');
        org.junit.Assert.assertTrue("'" + byte20 + "' != '" + (byte) 1 + "'", byte20 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '0' + "'", char21 == '0');
    }

    @Test
    public void test02589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02589");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, (int) (byte) 1, "", 10487362, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02590");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        java.lang.Class<?> wildcardClass24 = booleanArray8.getClass();
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(wildcardClass24);
    }

    @Test
    public void test02591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02591");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 1, booleanArray12, (int) (byte) 0, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02592");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        long long11 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray5, (int) 'd', 100L, 0, 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray5, 0, 0);
        short short20 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray15, 32, (short) (byte) 100, 10487362, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary((int) '5', 0, booleanArray15, 0, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 100L + "'", long11 == 100L);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'b' + "'", char12 == 'b');
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) 100 + "'", short20 == (short) 100);
    }

    @Test
    public void test02593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02593");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("3", (int) (byte) 0, (long) 48, (int) (short) 10, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 1 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02594");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 10, 5, "h5000000000", 11, (-1));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h5000000000" + "'", str5, "h5000000000");
    }

    @Test
    public void test02595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02595");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", (int) '#', 0, (int) '5', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02596");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray10, 0, (int) (short) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray30);
        // The following exception was thrown during execution in test generation
        try {
            char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray30, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 53 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '8' + "'", char27 == '8');
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
    }

    @Test
    public void test02597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02597");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) -1, 98, "3", (int) (short) 100, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "3" + "'", str5, "3");
    }

    @Test
    public void test02598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02598");
        byte[] byteArray16 = new byte[] { (byte) 10, (byte) 0 };
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray16, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray16, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray24, (int) '2', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray24, (int) 'a', (int) (byte) 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray30, 13, (int) (short) -1);
        int int38 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray30, 0, (int) ' ', 97, 0);
        byte[] byteArray41 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray30, 97, (-1));
        byte[] byteArray44 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray41, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray47 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', 5, byteArray41, 2, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID49 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray47, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 32 + "'", int38 == 32);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02599");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray7, 0, (int) (short) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.intToByteArray(50, (-1), byteArray15, 98, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray15, 8, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02600");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('0');
        // The following exception was thrown during execution in test generation
        try {
            long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 50, 5L, 4, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, false });
    }

    @Test
    public void test02601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02601");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", (int) '#', (short) 0, (int) (short) 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02602");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(10, 0, "h2300000000000", 1, (int) (short) 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h2300000000000" + "'", str5, "h2300000000000");
    }

    @Test
    public void test02603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02603");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray5, (int) '2', 0);
        short short26 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray21, (int) '8', (short) (byte) 1, (int) '5', (int) (byte) 0);
        long long31 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray21, 4, (long) '#', (int) '1', 0);
        int int36 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray21, 10487362, 0, 4, (-1));
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID38 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray21, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + short26 + "' != '" + (short) 1 + "'", short26 == (short) 1);
        org.junit.Assert.assertTrue("'" + long31 + "' != '" + 35L + "'", long31 == 35L);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
    }

    @Test
    public void test02604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02604");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29);
        int int35 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray29, (int) '4', 11, (int) (byte) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.longToBinary((long) '6', (int) (byte) 100, booleanArray29, (int) '#', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 11 + "'", int35 == 11);
    }

    @Test
    public void test02605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02605");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 10 };
        long long9 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', (int) '8', shortArray4, (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 8, 53, (int) 'a', (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 1L + "'", long9 == 1L);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) -1, (short) 10 });
    }

    @Test
    public void test02606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02606");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            byte byte24 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) '0', (byte) 10, (int) (short) 10, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + byte18 + "' != '" + (byte) 1 + "'", byte18 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
    }

    @Test
    public void test02607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02607");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) (byte) 10, booleanArray3, (int) 'b', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long12 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) (short) 0, (long) 'a', 6, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 4 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
    }

    @Test
    public void test02608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02608");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short17 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray12, (int) '4', (short) 1, 0, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, true, true });
    }

    @Test
    public void test02609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02609");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 0, 6, 32, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
    }

    @Test
    public void test02610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02610");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 1, 32, shortArray17, 13, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray(0L, 0, shortArray17, 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'd', 0, shortArray17, 97, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray20);
        org.junit.Assert.assertArrayEquals(shortArray20, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02611");
        boolean[] booleanArray4 = new boolean[] { true, false, true, true };
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray4);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray4);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray4, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=49");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'd' + "'", char5 == 'd');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
    }

    @Test
    public void test02612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02612");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 100, (long) '#', (int) (byte) -1, (int) (short) -1);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray((long) 6, (int) (short) -1, byteArray4, 97, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray17, 50, (short) (byte) 1, 0, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 35L + "'", long14 == 35L);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02613");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray14, 4, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray((int) '0', (int) ' ', shortArray22, 4, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] {});
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] {});
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 100 + "'", int19 == 100);
        org.junit.Assert.assertNotNull(shortArray22);
        org.junit.Assert.assertArrayEquals(shortArray22, new short[] {});
    }

    @Test
    public void test02614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02614");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.longToBinary((long) 13, (int) (short) 1, booleanArray8, 98, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 98 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
    }

    @Test
    public void test02615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02615");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        byte byte29 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, (int) (byte) 100, (byte) 10, (int) (short) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.intToBinary((int) '1', (int) (short) 1, booleanArray10, (int) (byte) 100, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte29 + "' != '" + (byte) 10 + "'", byte29 == (byte) 10);
    }

    @Test
    public void test02616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02616");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray11, 100, 0);
        int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', 52, intArray11, 10487362, 0);
        long long30 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 0, (long) '1', 4, (int) (byte) 1);
        long long35 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) '6', 35L, 53, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long40 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) ' ', (long) (short) 1, 53, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 0L + "'", long16 == 0L);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray22);
        org.junit.Assert.assertArrayEquals(intArray22, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertArrayEquals(intArray25, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long30 + "' != '" + 1553L + "'", long30 == 1553L);
        org.junit.Assert.assertTrue("'" + long35 + "' != '" + 35L + "'", long35 == 35L);
    }

    @Test
    public void test02617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02617");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h500000000000", 53, (short) 1, 8, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02618");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", 1, (-1), 2, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02619");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray8, 10, (int) (short) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte30 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) '6', (byte) 10, (int) 'a', (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
    }

    @Test
    public void test02620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02620");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('4');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        java.lang.Class<?> wildcardClass4 = booleanArray1.getClass();
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '4' + "'", char3 == '4');
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test02621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02621");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray10, (int) '1', 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        int int34 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, 1, (int) (byte) 100, (int) (short) 10, (int) (byte) 0);
        boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.intToBinary(97, (int) (byte) -1, booleanArray10, 1, (int) (short) 0);
        char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray37, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short44 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray37, 2, (short) (byte) 10, (int) '2', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '2' + "'", char29 == '2');
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 100 + "'", int34 == 100);
        org.junit.Assert.assertNotNull(booleanArray37);
        assertBooleanArrayEquals(booleanArray37, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '4' + "'", char39 == '4');
    }

    @Test
    public void test02622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02622");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, 0, booleanArray10, (int) (byte) -1, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '8' + "'", char27 == '8');
    }

    @Test
    public void test02623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02623");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14, (int) (byte) 1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray14, 0, (int) (short) 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray34);
        byte byte40 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray34, (int) '1', (byte) 0, 2, (int) (byte) -1);
        char char41 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray34);
        boolean[] booleanArray44 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 1, (int) (short) -1, booleanArray34, (int) '4', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray47 = org.apache.commons.lang3.Conversion.longToBinary(10L, 2, booleanArray34, (int) '5', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 53 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '8' + "'", char31 == '8');
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + byte40 + "' != '" + (byte) 0 + "'", byte40 == (byte) 0);
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '0' + "'", char41 == '0');
        org.junit.Assert.assertNotNull(booleanArray44);
        assertBooleanArrayEquals(booleanArray44, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02624");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 0, 50, byteArray18, 0, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02625");
        byte[] byteArray18 = new byte[] { (byte) 10, (byte) 0 };
        int int23 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray18, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray18, 0, (int) (short) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray26, (int) '2', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray26, (int) 'a', (int) (byte) 0);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray32, 13, (int) (short) -1);
        int int40 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray32, 0, (int) ' ', 97, 0);
        byte[] byteArray43 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray32, 97, (-1));
        byte[] byteArray46 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray43, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray49 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', 5, byteArray43, 2, 0);
        long long54 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray43, (int) '0', 50L, 32, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray57 = org.apache.commons.lang3.Conversion.intToByteArray(32, (int) '0', byteArray43, 100, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 32 + "'", int40 == 32);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long54 + "' != '" + 50L + "'", long54 == 50L);
    }

    @Test
    public void test02626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02626");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray8, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray11, 4, 2, (int) (short) -1, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 4 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, false });
    }

    @Test
    public void test02627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02627");
        short[] shortArray6 = new short[] { (byte) -1, (byte) 10 };
        long long11 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray6, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', (int) '8', shortArray6, (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray(0, 48, shortArray14, (int) (short) -1, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 1L + "'", long11 == 1L);
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) -1, (short) 10 });
    }

    @Test
    public void test02628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02628");
        short[] shortArray9 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long14 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray9, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray9, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray(6, 13, shortArray17, 10, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray9);
        org.junit.Assert.assertArrayEquals(shortArray9, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 1L + "'", long14 == 1L);
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
    }

    @Test
    public void test02629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02629");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 11, (byte) 10, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            byte byte21 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 5, (byte) 1, (int) 'd', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + byte12 + "' != '" + (byte) 10 + "'", byte12 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
    }

    @Test
    public void test02630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02630");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray26, (int) ' ', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) '1', 35, byteArray29, (int) '5', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long37 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray29, 50, 54307L, 52, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02631");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.longToBinary(100L, 35, booleanArray8, 52, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short29 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, (int) '1', (short) (byte) 0, 1, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02632");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray10, (int) (short) 1, (int) (short) -1);
        int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long31 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) '8', (long) 11, 100, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 10L + "'", long18 == 10L);
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 1 + "'", int26 == 1);
    }

    @Test
    public void test02633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02633");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray12, 0, (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        byte byte38 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray32, (int) '1', (byte) 0, 2, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray41 = org.apache.commons.lang3.Conversion.intToBinary(100, (int) '2', booleanArray32, 97, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '8' + "'", char29 == '8');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + byte38 + "' != '" + (byte) 0 + "'", byte38 == (byte) 0);
    }

    @Test
    public void test02634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02634");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '5', (int) '1', "h0000000000", (int) (short) 100, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02635");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray14, (int) (short) 100, 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray17, 0, (long) (short) 1, 0, 1);
        long long27 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray17, 48, (long) (short) 0, (int) '0', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray30 = org.apache.commons.lang3.Conversion.intToShortArray(0, (int) '6', shortArray17, (int) '8', (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] {});
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] {});
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] {});
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 1L + "'", long22 == 1L);
        org.junit.Assert.assertTrue("'" + long27 + "' != '" + 0L + "'", long27 == 0L);
    }

    @Test
    public void test02636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02636");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("hi!", 8, (short) 257, 0, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 8 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02637");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) ' ', 32, "h5000000000", 10487362, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02638");
        java.util.UUID uUID0 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray11, 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray19, (int) '2', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray19, (int) 'a', (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray25, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray28, 32, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02639");
        byte[] byteArray2 = new byte[] { (byte) 10, (byte) 0 };
        int int7 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray2, 98, (long) (short) 10, 0, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 98 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test02640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02640");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('8');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) ' ', booleanArray3, (int) (byte) 10, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '1' + "'", char4 == '1');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '1' + "'", char5 == '1');
    }

    @Test
    public void test02641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02641");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.intToBinary((int) '5', (int) '4', booleanArray12, (int) 'd', (int) (short) 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '4' + "'", char35 == '4');
    }

    @Test
    public void test02642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02642");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray18, (int) 'a', (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray24, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID29 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray24, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02643");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigit((int) (short) 0);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '0' + "'", char1 == '0');
    }

    @Test
    public void test02644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02644");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 1, (-1), "h5000000000", 5, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02645");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) '1', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray9, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray9, 0, 2);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(8L, (int) (short) 1, byteArray28, (int) '4', (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 0, (byte) 0 });
    }

    @Test
    public void test02646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02646");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('a');
        // The following exception was thrown during execution in test generation
        try {
            char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
    }

    @Test
    public void test02647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02647");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0((int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 257");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02648");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray(11, (int) (byte) 10, shortArray14, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray(1L, (int) (byte) 0, shortArray33, (int) (short) -1, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 10L + "'", long22 == 10L);
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02649");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 0, (long) (byte) 10, 11, (int) '2');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 1, (int) (short) -1, byteArray7, 100, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10L + "'", long12 == 10L);
    }

    @Test
    public void test02650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02650");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.longToByteArray(1553L, 98, byteArray5, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray13, (int) (short) 257, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02651");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 10, 49, "h2300000000000", 5, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02652");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray5, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 1, (int) (byte) 1, booleanArray8, (int) '8', (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 56 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
    }

    @Test
    public void test02653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02653");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) (byte) 10, booleanArray3, (int) 'b', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int12 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, (int) 'b', (int) 'a', (int) 'b', (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
    }

    @Test
    public void test02654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02654");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) '0', 6, "h0000000000", (int) (byte) 10, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02655");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 8, (byte) 100, 98, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '4' + "'", char9 == '4');
    }

    @Test
    public void test02656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02656");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray5, 52, (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray18, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray18, (int) (short) -1, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) -1 + "'", short10 == (short) -1);
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) 0 + "'", short15 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
    }

    @Test
    public void test02657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02657");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.longToBinary(100L, (int) (short) 257, booleanArray8, (int) (short) 10, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
    }

    @Test
    public void test02658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02658");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) '1', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray9, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray9, 0, 2);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray((int) '4', (-1), byteArray9, (int) '1', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long36 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray31, (int) 'd', (long) 35, (int) '1', (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 0, (byte) 0 });
    }

    @Test
    public void test02659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02659");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("hi!", (int) 'b', (long) '2', 13, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 98 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02660");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 10, 49, byteArray6, (int) ' ', 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02661");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray16, (int) '2', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray16, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID24 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray16, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02662");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(97L, (int) (short) 0, "", 50, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 50 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02663");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h500000000000", 53, (short) 0, 52, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02664");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h2300000000000", (int) '0', (byte) 10, (int) (byte) 1, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02665");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 0, 0, "h500000000000", (int) (short) 1, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02666");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("", 2, 32L, 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 32L + "'", long5 == 32L);
    }

    @Test
    public void test02667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02667");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", (int) (short) 257, (byte) 1, (int) '5', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02668");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 98 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'b' + "'", char12 == 'b');
    }

    @Test
    public void test02669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02669");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        java.lang.Class<?> wildcardClass3 = booleanArray1.getClass();
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'd' + "'", char2 == 'd');
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test02670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02670");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 100, (int) '6', "", 0, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02671");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        long long7 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, (int) 'd', 100L, 0, 0);
        long long12 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, (int) (byte) -1, 0L, (int) 'd', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'b' + "'", char2 == 'b');
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 0L + "'", long12 == 0L);
    }

    @Test
    public void test02672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02672");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(4L, (int) (byte) 0, byteArray5, 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID23 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray5, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02673");
        byte[] byteArray18 = new byte[] { (byte) 10, (byte) 0 };
        int int23 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray18, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray18, 0, (int) (short) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray26, (int) '2', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray26, (int) 'a', (int) (byte) 0);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray32, 13, (int) (short) -1);
        int int40 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray32, 0, (int) ' ', 97, 0);
        byte[] byteArray43 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray32, 97, (-1));
        byte[] byteArray46 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray43, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray49 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', (int) (short) 1, byteArray43, 100, (int) (byte) 0);
        byte[] byteArray52 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '#', byteArray49, 100, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short57 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray52, (int) ' ', (short) (byte) 1, (int) (short) 1, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 32 + "'", int40 == 32);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02674");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) 100, 2, "h5000000000", (int) '6', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02675");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray8, 10, (int) (short) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int30 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, 5, 5, 0, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
    }

    @Test
    public void test02676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02676");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h0000000000", (int) '4', 52, (int) 'd', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02677");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27);
        int int33 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray27, (int) '4', 11, (int) (byte) 1, (int) (short) -1);
        long long38 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray27, (int) '2', (long) 5, (int) (byte) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long43 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray27, (int) (byte) 10, (-1L), 2, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 11 + "'", int33 == 11);
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 5L + "'", long38 == 5L);
    }

    @Test
    public void test02678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02678");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", (-1), (long) '2', (int) (byte) 100, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02679");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('5');
        long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 97, (long) 13, 6, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 100 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, true });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 13L + "'", long6 == 13L);
    }

    @Test
    public void test02680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02680");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray7, 0, (short) -1, (int) 'a', 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
    }

    @Test
    public void test02681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02681");
        int[] intArray3 = new int[] { '5' };
        int[] intArray6 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray3, (-1), (-1));
        // The following exception was thrown during execution in test generation
        try {
            long long11 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray6, (int) 'a', 10L, 5, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 53 });
    }

    @Test
    public void test02682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02682");
        short[] shortArray7 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long12 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray7, (int) 'd', (int) (short) 0);
        int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) '5', (int) '0', 10487362, 0);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) (byte) -1, 10487362, (int) (byte) 1, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) '2', (int) 'a', (int) '2', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 1L + "'", long12 == 1L);
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 48 + "'", int20 == 48);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 10487362 + "'", int25 == 10487362);
    }

    @Test
    public void test02683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02683");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray15 = org.apache.commons.lang3.Conversion.longToShortArray(0L, (int) '5', shortArray12, (int) '#', 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
    }

    @Test
    public void test02684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02684");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] {};
        short short8 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray3, 52, (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray3, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, 2, (short) (byte) 100, 5, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 2 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) -1 + "'", short8 == (short) -1);
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) 0 + "'", short13 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
    }

    @Test
    public void test02685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02685");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray5, 0, (int) (short) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, (int) (short) 10, 0L, 52, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray5, 97, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 0L + "'", long18 == 0L);
    }

    @Test
    public void test02686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02686");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        java.lang.Class<?> wildcardClass28 = booleanArray10.getClass();
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test02687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02687");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray6, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray17, (int) 'a', (short) -1, 0, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02688");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, 0, 13, 50, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02689");
        short[] shortArray7 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long12 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 52, (long) (short) 1, 11, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray(2, (int) (byte) 0, shortArray7, 8, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 1L + "'", long12 == 1L);
    }

    @Test
    public void test02690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02690");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray12, 48, 0);
        short[] shortArray26 = org.apache.commons.lang3.Conversion.longToShortArray(98L, (int) (short) 0, shortArray23, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int31 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray26, 1, 0, 8, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 10L + "'", long20 == 10L);
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray26);
        org.junit.Assert.assertArrayEquals(shortArray26, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02691");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.longToBinary((long) 'd', (int) (short) 0, booleanArray8, 97, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '0' + "'", char15 == '0');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '0' + "'", char16 == '0');
    }

    @Test
    public void test02692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02692");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.shortToBinary((short) 0, 100, booleanArray2, 100, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02693");
        java.util.UUID uUID0 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray11, 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray19, (int) '2', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray19, (int) 'a', (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) (short) -1, byteArray25, 8, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray25, 4, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02694");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", 10, (int) (short) 0, 0, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02695");
        int[] intArray9 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray9, 11, (int) (byte) 0);
        int[] intArray20 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray9, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray20, 0, (long) 48, 98, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 0L + "'", long14 == 0L);
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray20);
        org.junit.Assert.assertArrayEquals(intArray20, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test02696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02696");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(1553L, 4, "h2300000000000", (int) '2', 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h2300000000000" + "'", str5, "h2300000000000");
    }

    @Test
    public void test02697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02697");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, (int) (short) 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray12, (int) '1', 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.longToBinary((long) 13, 4, booleanArray12, 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.intToBinary(50, 35, booleanArray12, (int) ' ', 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '2' + "'", char28 == '2');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '4' + "'", char30 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '2' + "'", char31 == '2');
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02698");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray2, 52, (int) (byte) 0);
        short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) 'd', (short) 10, (int) 'd', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray2, (-1), (long) (byte) 10, 98, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 0 + "'", short12 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) 10 + "'", short20 == (short) 10);
    }

    @Test
    public void test02699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02699");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((-1), (int) '0', "h2300000000000", 8, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02700");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '5', (int) '1', "h0000000000", 100, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02701");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray12, 4, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) '6', 53, 0, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 100 + "'", int17 == 100);
        org.junit.Assert.assertNotNull(shortArray20);
        org.junit.Assert.assertArrayEquals(shortArray20, new short[] {});
    }

    @Test
    public void test02702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02702");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, 11, "h500000000000", 52, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02703");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("3", (int) (short) 257, (int) (short) -1, (int) '2', (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02704");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.longToByteArray(1553L, 98, byteArray4, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) '5', (int) '6', 10, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02705");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) '2', (int) '8', "3", 50, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 50 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02706");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 48 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'd' + "'", char2 == 'd');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + 'b' + "'", char3 == 'b');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'd' + "'", char4 == 'd');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'b' + "'", char5 == 'b');
    }

    @Test
    public void test02707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02707");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray5, (int) (byte) 0, (int) (byte) -1);
        int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray((long) 32, 10, intArray13, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 6, (long) (byte) 100, 100, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray16);
        org.junit.Assert.assertArrayEquals(intArray16, new int[] { 100 });
    }

    @Test
    public void test02708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02708");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray8, (int) 'b', (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) '1', (int) (short) 257, (int) '8', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '2' + "'", char18 == '2');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
    }

    @Test
    public void test02709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02709");
        int[] intArray7 = new int[] { '5' };
        int[] intArray10 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray7, (-1), (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) '4', (int) '#', intArray7, (int) (short) -1, (int) (short) 0);
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 4, (long) (-1), 8, (int) (byte) -1);
        long long23 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) (byte) 100, 56L, (int) 'b', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray26 = org.apache.commons.lang3.Conversion.longToIntArray(49L, (int) (short) 10, intArray13, 4, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray10);
        org.junit.Assert.assertArrayEquals(intArray10, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 53 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + (-1L) + "'", long18 == (-1L));
        org.junit.Assert.assertTrue("'" + long23 + "' != '" + 56L + "'", long23 == 56L);
    }

    @Test
    public void test02710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02710");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'a' + "'", char7 == 'a');
    }

    @Test
    public void test02711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02711");
        boolean[] booleanArray10 = new boolean[] { true, false, true, true };
        char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray10, 8, (int) (byte) 0);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 100, booleanArray15, (int) (short) 1, 0);
        int int23 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray15, 1, 50, (int) ' ', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary(50, 49, booleanArray15, (int) '4', 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + 'd' + "'", char11 == 'd');
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'b' + "'", char12 == 'b');
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray18);
        assertBooleanArrayEquals(booleanArray18, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 50 + "'", int23 == 50);
    }

    @Test
    public void test02712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02712");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 10, 5, "", (int) '1', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02713");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray12, 98, (long) '2', 0, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, (int) 'b', byteArray12, 48, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 50L + "'", long17 == 50L);
    }

    @Test
    public void test02714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02714");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02715");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", 50, (long) 98, (int) '1', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02716");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, 50, (long) 5, 5, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02717");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = new byte[] {};
        short short6 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray1, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray1, 0, 2, (int) ' ', 52);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, 4, 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, 4, (int) (short) 0, 10487362, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long24 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray14, 10487362, 50L, 1, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test02718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02718");
        int[] intArray7 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        long long17 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) '0', (long) 100, (int) '0', 0);
        long long22 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 52, 97L, (int) 'd', (-1));
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray(0L, 10, intArray7, (int) '8', 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 0L + "'", long12 == 0L);
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 100L + "'", long17 == 100L);
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 97L + "'", long22 == 97L);
    }

    @Test
    public void test02719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02719");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray10, (int) '1', 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.intToBinary(52, (int) (byte) 1, booleanArray10, 100, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '2' + "'", char29 == '2');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
    }

    @Test
    public void test02720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02720");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("3", (int) (byte) 100, 32, 0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02721");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", 13, (short) -1, (int) '2', (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02722");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) -1, (int) (byte) 10, "h2300000000000", (int) (short) 257, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02723");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 5, (int) (byte) -1, "3", 2, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02724");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, (int) '0', "3", 0, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02725");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.intToBinary(0, 8, booleanArray12, (int) '8', (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
    }

    @Test
    public void test02726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02726");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h500000000000", 100, 52, (int) '0', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02727");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("3", 98, (short) -1, (int) 'a', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02728");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        java.lang.Class<?> wildcardClass12 = booleanArray7.getClass();
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '4' + "'", char9 == '4');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '4' + "'", char10 == '4');
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + '4' + "'", char11 == '4');
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test02729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02729");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray10, (int) 'b', (int) (byte) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 10, booleanArray10, 0, (int) (short) -1);
        java.lang.Class<?> wildcardClass24 = booleanArray23.getClass();
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(wildcardClass24);
    }

    @Test
    public void test02730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02730");
        java.util.UUID uUID2 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray9, 0, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray9, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray9, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, 48, byteArray9, (int) '8', (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02731");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, (int) 'b', "h2300000000000", 11, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02732");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray17, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID22 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray20, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) -1 + "'", short9 == (short) -1);
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 0 + "'", short14 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
    }

    @Test
    public void test02733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02733");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = new byte[] {};
        short short6 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray1, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray1, 0, 2, (int) ' ', 52);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, 4, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long19 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray1, (int) ' ', (long) 52, 32, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
    }

    @Test
    public void test02734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02734");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', (int) '8', booleanArray10, (int) 'b', (int) (short) 0);
        byte byte35 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, (int) 'd', (byte) 0, (int) (short) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short40 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray10, 1, (short) 1, (-1), 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '8' + "'", char27 == '8');
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte35 + "' != '" + (byte) 0 + "'", byte35 == (byte) 0);
    }

    @Test
    public void test02735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02735");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        int int28 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) -1, 50, shortArray12, 32, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 0, (long) 11, (int) (short) 1, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 10L + "'", long20 == 10L);
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 1 + "'", int28 == 1);
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02736");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray3, (int) (byte) 100, 0);
        short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, 1, (short) (byte) 100, (int) (byte) 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 49 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 100 + "'", short12 == (short) 100);
    }

    @Test
    public void test02737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02737");
        byte[] byteArray0 = new byte[] {};
        short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (byte) 1, (short) 0, 0, 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 0, (long) '#', (int) '0', (int) '4');
        // The following exception was thrown during execution in test generation
        try {
            short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, 11, (short) -1, (int) (byte) 100, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) 0 + "'", short10 == (short) 0);
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 35L + "'", long15 == 35L);
    }

    @Test
    public void test02738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02738");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray8, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray22 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 0, byteArray19, 49, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02739");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -1, 0, "3", 4, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02740");
        java.util.UUID uUID0 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray11, 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray19, (int) '2', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray19, (int) 'a', (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray25, 13, (int) (short) -1);
        long long33 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray28, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        int int38 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray28, 13, 10487362, 32, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray41 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray28, (int) 'a', 5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long33 + "' != '" + 100L + "'", long33 == 100L);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 10487362 + "'", int38 == 10487362);
    }

    @Test
    public void test02741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02741");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h0000000000", 2, 0L, (int) (short) 10, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 11 out of bounds for length 11");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02742");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray34);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.intToBinary(49, 0, booleanArray34, (int) '6', 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
    }

    @Test
    public void test02743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02743");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray31, (-1), (int) (byte) 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray31);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray31);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, 32, booleanArray31, (int) (byte) 100, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
    }

    @Test
    public void test02744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02744");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) 'a', (int) '8', "hi!", (int) (byte) 1, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02745");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray5, (-1), (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 0, intArray13, (int) (byte) 10, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 100 });
    }

    @Test
    public void test02746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02746");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray10 = org.apache.commons.lang3.Conversion.intToByteArray((int) '6', 97, byteArray4, 0, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
    }

    @Test
    public void test02747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02747");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 0, 0, "3", 4, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02748");
        int[] intArray9 = new int[] { '5' };
        int[] intArray12 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray9, (-1), (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray9, (int) (short) 1, 0);
        int[] intArray18 = org.apache.commons.lang3.Conversion.longToIntArray((long) '8', (int) '4', intArray15, (int) (byte) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) '#', 35, intArray18, 48, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray12);
        org.junit.Assert.assertArrayEquals(intArray12, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray18);
        org.junit.Assert.assertArrayEquals(intArray18, new int[] { 53 });
    }

    @Test
    public void test02749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02749");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 100, 4, "", 0, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02750");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(1553L, 98, byteArray6, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 100, byteArray14, 11, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02751");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray4, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray4, 4, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02752");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        // The following exception was thrown during execution in test generation
        try {
            char char3 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 10 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
    }

    @Test
    public void test02753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02753");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) -1, 13, "hi!", 49, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02754");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray25, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=13");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '1' + "'", char26 == '1');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '1' + "'", char27 == '1');
    }

    @Test
    public void test02755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02755");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 100, booleanArray13, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray16, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray16);
        assertBooleanArrayEquals(booleanArray16, new boolean[] { true, false, true, true });
    }

    @Test
    public void test02756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02756");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray8, 10, (int) (short) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            byte byte29 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) (byte) 1, (byte) 0, 35, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
    }

    @Test
    public void test02757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02757");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h500000000000", (int) '2', (long) 52, 52, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02758");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02759");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.longToBinary((long) 5, (int) '6', booleanArray3, 0, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'd' + "'", char4 == 'd');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'b' + "'", char5 == 'b');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'd' + "'", char6 == 'd');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, true });
    }

    @Test
    public void test02760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02760");
        byte[] byteArray18 = new byte[] { (byte) 10, (byte) 0 };
        int int23 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray18, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray18, 0, (int) (short) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray26, (int) '2', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray26, (int) 'a', (int) (byte) 0);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray32, 13, (int) (short) -1);
        int int40 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray32, 0, (int) ' ', 97, 0);
        byte[] byteArray43 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray32, 97, (-1));
        byte[] byteArray46 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray43, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray49 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', (int) (short) 1, byteArray43, 100, (int) (byte) 0);
        byte[] byteArray52 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '#', byteArray49, 100, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short57 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray49, (int) '0', (short) 0, (int) '1', 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 32 + "'", int40 == 32);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02761");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray34);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray34);
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.longToBinary((long) '0', (int) '5', booleanArray34, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char42 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray34, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=53");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertNotNull(booleanArray40);
        assertBooleanArrayEquals(booleanArray40, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02762");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            byte byte36 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, (int) (short) 257, (byte) -1, 2, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '2' + "'", char31 == '2');
    }

    @Test
    public void test02763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02763");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", (int) (byte) 100, (byte) 100, 6, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02764");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        int int17 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) (short) 100, (int) (short) 1, 4, (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'b' + "'", char12 == 'b');
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 1 + "'", int17 == 1);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'b' + "'", char18 == 'b');
    }

    @Test
    public void test02765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02765");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray12, (int) 'b', (int) (byte) 0);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, (int) '6', booleanArray12, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, 53, booleanArray24, (int) '6', (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertNotNull(booleanArray21);
        assertBooleanArrayEquals(booleanArray21, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02766");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, 35, (long) (short) 10, (int) (byte) 100, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
    }

    @Test
    public void test02767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02767");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray18, (int) 'a', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray((long) (short) -1, 10487362, byteArray18, 50, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02768");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, 100, byteArray7, (int) (short) 1, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 100L + "'", long12 == 100L);
    }

    @Test
    public void test02769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02769");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.intToShortArray(32, (int) '2', shortArray14, (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', (int) (short) 10, shortArray14, (int) (short) 10, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 10L + "'", long22 == 10L);
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02770");
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 1, 5, byteArray2, 4, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot store to byte/boolean array because \"dst\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02771");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 52, (long) 10487362, (int) (short) -1, (int) (short) -1);
        char char7 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            int int13 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray1, (int) '#', (int) (byte) 0, 100, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10487362L + "'", long6 == 10487362L);
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'b' + "'", char7 == 'b');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'd' + "'", char8 == 'd');
    }

    @Test
    public void test02772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02772");
        java.util.UUID uUID0 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray21, (int) 'a', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray27, (int) ' ', 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray((long) '1', 35, byteArray30, (int) '5', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray33, 4, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02773");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray31, (-1), (int) (byte) 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray31);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 13, booleanArray31, 5, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '4' + "'", char35 == '4');
    }

    @Test
    public void test02774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02774");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('6');
        // The following exception was thrown during execution in test generation
        try {
            byte byte6 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, 0, (byte) -1, 2, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, true, false });
    }

    @Test
    public void test02775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02775");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray17, (int) '1', (int) (byte) -1);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray20, (int) (short) 1, (-1));
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray20, (int) (byte) 1, (int) (short) -1);
        long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray31, 100, (long) 49, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int41 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray31, (int) '4', 13, 2, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray20);
        org.junit.Assert.assertArrayEquals(shortArray20, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 50 + "'", int25 == 50);
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 49L + "'", long36 == 49L);
    }

    @Test
    public void test02776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02776");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', (int) '8', booleanArray10, (int) 'b', (int) (short) 0);
        byte byte35 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, (int) 'd', (byte) 0, (int) (short) 10, (int) (byte) 0);
        char char36 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 8 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '8' + "'", char27 == '8');
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte35 + "' != '" + (byte) 0 + "'", byte35 == (byte) 0);
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '4' + "'", char37 == '4');
    }

    @Test
    public void test02777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02777");
        int[] intArray3 = new int[] { (short) 100 };
        long long8 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray3, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray3, (int) (byte) 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray3, (int) '0', (long) '0', (int) '4', 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 100 });
    }

    @Test
    public void test02778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02778");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(6, 48, "hi!", 2, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02779");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray19, (int) '1', (int) (byte) -1);
        int int27 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray22, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray22, (int) (short) 1, (-1));
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray22, (int) (byte) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) -1, 5, shortArray22, 8, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray22);
        org.junit.Assert.assertArrayEquals(shortArray22, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 50 + "'", int27 == 50);
        org.junit.Assert.assertNotNull(shortArray30);
        org.junit.Assert.assertArrayEquals(shortArray30, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02780");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray21, 0, (int) (short) 0);
        int int29 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray21, 0, (int) (short) 100, 52, 5);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray21, 0, (long) 53, 1, (int) (short) -1);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.intToByteArray(0, 5, byteArray21, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray40 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 2, byteArray37, 0, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) -1 + "'", short13 == (short) -1);
        org.junit.Assert.assertTrue("'" + short18 + "' != '" + (short) 0 + "'", short18 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 100 + "'", int29 == 100);
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 53L + "'", long34 == 53L);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
    }

    @Test
    public void test02781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02781");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray8, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray19, 50, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray22, (int) (byte) 0, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02782");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        short short14 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray5, (int) '8', (short) 1, (int) '4', 0);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.intToBinary((int) '4', (-1), booleanArray5, (int) '#', (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray17);
        java.lang.Class<?> wildcardClass19 = booleanArray17.getClass();
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 1 + "'", short14 == (short) 1);
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test02783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02783");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray5, 0, 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        short short15 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray5, (int) '#', (short) (byte) 10, (int) (short) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.longToBinary(49L, (int) 'a', booleanArray5, (int) '8', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'a' + "'", char9 == 'a');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'a' + "'", char10 == 'a');
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) 10 + "'", short15 == (short) 10);
    }

    @Test
    public void test02784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02784");
        java.util.UUID uUID0 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray21, (int) 'a', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray27, 13, (int) (short) -1);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray(100L, 8, byteArray30, 10487362, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray30, (int) '2', (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02785");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray(50, (-1), byteArray14, 98, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int22 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray17, (int) (short) 10, (int) '6', (int) (byte) -1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02786");
        byte[] byteArray16 = new byte[] { (byte) 10, (byte) 0 };
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray16, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray16, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray24, (int) '2', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray24, (int) 'a', (int) (byte) 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray30, 13, (int) (short) -1);
        int int38 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray30, 0, (int) ' ', 97, 0);
        byte[] byteArray41 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray30, 97, (-1));
        byte[] byteArray44 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray41, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray47 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', 5, byteArray41, 2, 0);
        long long52 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray41, (int) '0', 50L, 32, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long57 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray41, (int) (byte) 0, (long) 4, (int) ' ', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 32 + "'", int38 == 32);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long52 + "' != '" + 50L + "'", long52 == 50L);
    }

    @Test
    public void test02787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02787");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", 8, 50L, 8, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02788");
        byte[] byteArray3 = new byte[] { (byte) -1 };
        short short8 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (-1), (short) (byte) 0, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray11 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, 6, byteArray3, 100, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) -1 });
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) 0 + "'", short8 == (short) 0);
    }

    @Test
    public void test02789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02789");
        int[] intArray9 = new int[] { (short) 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray9, (-1), (int) (short) -1);
        long long22 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray9, (int) '8', 0);
        long long30 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) '8', (long) 50, 11, (int) (byte) -1);
        int[] intArray33 = org.apache.commons.lang3.Conversion.longToIntArray((long) 100, 0, intArray9, (int) '4', 0);
        int[] intArray36 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, 35, intArray33, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray33, (int) ' ', (long) 97, 11, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10L + "'", long14 == 10L);
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 100L + "'", long22 == 100L);
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertArrayEquals(intArray25, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long30 + "' != '" + 50L + "'", long30 == 50L);
        org.junit.Assert.assertNotNull(intArray33);
        org.junit.Assert.assertArrayEquals(intArray33, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray36);
        org.junit.Assert.assertArrayEquals(intArray36, new int[] { 100 });
    }

    @Test
    public void test02790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02790");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('8');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        java.lang.Class<?> wildcardClass4 = booleanArray1.getClass();
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '1' + "'", char2 == '1');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '1' + "'", char3 == '1');
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test02791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02791");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, (-1), "h500000000000", 48, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02792");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.shortToBinary((short) 0, (int) (byte) 0, booleanArray8, 4, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '4' + "'", char22 == '4');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
    }

    @Test
    public void test02793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02793");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, (int) (short) 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray12, (int) '1', 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.longToBinary((long) 13, 4, booleanArray12, 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (short) 1, booleanArray12, 49, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '2' + "'", char28 == '2');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '4' + "'", char30 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '2' + "'", char31 == '2');
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02794");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray16 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 100, shortArray10, (-1), (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02795");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        char char34 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29);
        // The following exception was thrown during execution in test generation
        try {
            int int40 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray29, 10487362, (int) (short) 100, (int) (byte) 10, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
    }

    @Test
    public void test02796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02796");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25);
        // The following exception was thrown during execution in test generation
        try {
            short short31 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray25, 0, (short) -1, (int) '5', (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '1' + "'", char26 == '1');
    }

    @Test
    public void test02797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02797");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(11L, 0, "hi!", (int) ' ', 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test02798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02798");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray9, 11, (byte) 10, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.shortToBinary((short) 100, (int) (byte) 1, booleanArray9, (int) '#', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray20, 50, (long) 13, 0, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 50 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + byte14 + "' != '" + (byte) 10 + "'", byte14 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '4' + "'", char17 == '4');
        org.junit.Assert.assertNotNull(booleanArray20);
        assertBooleanArrayEquals(booleanArray20, new boolean[] { false, true, false, false });
    }

    @Test
    public void test02799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02799");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h2300000000000", 10487362, (byte) -1, 6, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02800");
        boolean[] booleanArray10 = new boolean[] { true, false, true, true };
        char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray10, 8, (int) (byte) 0);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 100, booleanArray15, (int) (short) 1, 0);
        int int23 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray15, 1, 50, (int) ' ', (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray15);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (byte) 100, booleanArray15, (int) 'd', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + 'd' + "'", char11 == 'd');
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'b' + "'", char12 == 'b');
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray18);
        assertBooleanArrayEquals(booleanArray18, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 50 + "'", int23 == 50);
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + 'b' + "'", char24 == 'b');
    }

    @Test
    public void test02801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02801");
        byte[] byteArray16 = new byte[] { (byte) 10, (byte) 0 };
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray16, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray16, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray24, (int) '2', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray24, (int) 'a', (int) (byte) 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray30, 13, (int) (short) -1);
        int int38 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray30, 0, (int) ' ', 97, 0);
        byte[] byteArray41 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray30, 97, (-1));
        byte[] byteArray44 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray41, (int) (byte) -1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray47 = org.apache.commons.lang3.Conversion.longToByteArray(97L, 32, byteArray41, (int) '5', (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 32 + "'", int38 == 32);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02802");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("h2300000000000", 2, (int) (byte) -1, 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test02803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02803");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("3", (int) '0', (int) (short) -1, (int) (short) 100, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02804");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) '1', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '1', byteArray9, 52, (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray(48, 52, byteArray25, (int) '5', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 10, (int) (byte) 10, byteArray28, 97, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02805");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray5, 52, (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray18, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray18, 13, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) -1 + "'", short10 == (short) -1);
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) 0 + "'", short15 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
    }

    @Test
    public void test02806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02806");
        short[] shortArray9 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long14 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray9, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray9, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray(52, (int) '1', shortArray9, 32, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray9);
        org.junit.Assert.assertArrayEquals(shortArray9, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 1L + "'", long14 == 1L);
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
    }

    @Test
    public void test02807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02807");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('a');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            long long7 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, (int) '8', (-1L), 8, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 56 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'a' + "'", char2 == 'a');
    }

    @Test
    public void test02808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02808");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray((int) '#', (int) 'd', shortArray12, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.longToShortArray((long) 2, 0, shortArray12, 1, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 10L + "'", long20 == 10L);
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02809");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, 1, (int) '5', 48, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02810");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("h0000000000", (int) (short) -1, (short) 257, (int) (byte) -1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 257 + "'", short5 == (short) 257);
    }

    @Test
    public void test02811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02811");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray4, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray12, 10487362, (short) (byte) 100, 0, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02812");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.shortToBinary((short) 0, (int) '4', booleanArray13, (int) 'd', 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
    }

    @Test
    public void test02813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02813");
        java.util.UUID uUID2 = null;
        byte[] byteArray7 = new byte[] {};
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray7, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray10, (-1), (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray13, 98, (long) '2', 0, (int) (short) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray13, 0, (int) (short) 0);
        short short26 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray21, (int) 'd', (short) 0, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(54L, (int) ' ', byteArray21, 35, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 50L + "'", long18 == 50L);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertTrue("'" + short26 + "' != '" + (short) 0 + "'", short26 == (short) 0);
    }

    @Test
    public void test02814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02814");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        int int19 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) (short) 100, (int) (short) 1, 4, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.longToBinary((long) 98, (int) (byte) -1, booleanArray8, (int) '2', 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + 'b' + "'", char14 == 'b');
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
    }

    @Test
    public void test02815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02815");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray18, (int) 'a', (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) (short) -1, byteArray24, 8, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int32 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray27, 0, 0, (int) (byte) 10, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02816");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, 97, (int) 'd', (int) 'b', 50);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02817");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 10, 32, "h2300000000000", 10487362, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02818");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long29 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray6, 10, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.longToByteArray(50L, 0, byteArray32, 52, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) -1 + "'", short11 == (short) -1);
        org.junit.Assert.assertTrue("'" + short16 + "' != '" + (short) 0 + "'", short16 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertTrue("'" + short24 + "' != '" + (short) 0 + "'", short24 == (short) 0);
        org.junit.Assert.assertTrue("'" + long29 + "' != '" + (-1L) + "'", long29 == (-1L));
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
    }

    @Test
    public void test02819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02819");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray10, 5, (int) (short) 1);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (byte) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 100, booleanArray10, 8, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '1' + "'", char29 == '1');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
    }

    @Test
    public void test02820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02820");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray7, 0, (int) (short) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray7, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray7, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID23 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray7, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02821");
        int[] intArray7 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray7, 11, (int) (byte) 0);
        java.lang.Class<?> wildcardClass16 = intArray15.getClass();
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 0L + "'", long12 == 0L);
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test02822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02822");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (byte) 1, booleanArray3, 5, (-1));
        // The following exception was thrown during execution in test generation
        try {
            long long12 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray7, 100, (long) '1', (int) (byte) 1, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
    }

    @Test
    public void test02823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02823");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('4');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, (int) (byte) 0);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            int int10 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray1, 35, (int) '5', (int) '0', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '2' + "'", char5 == '2');
    }

    @Test
    public void test02824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02824");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, 10, byteArray6, (int) (short) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, (int) '4', byteArray6, 6, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02825");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray29, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray(32L, 0, byteArray29, 11, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long42 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray37, 97, (long) 13, (int) (short) 257, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 100L + "'", long34 == 100L);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02826");
        boolean[] booleanArray4 = new boolean[] { false, false };
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 0, 32, booleanArray4, 100, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] { false, false });
    }

    @Test
    public void test02827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02827");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, (int) (short) 100, "hi!", 11, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02828");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 1, 0, "h500000000000", 100, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h500000000000" + "'", str5, "h500000000000");
    }

    @Test
    public void test02829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02829");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        short[] shortArray26 = org.apache.commons.lang3.Conversion.intToShortArray(32, (int) '2', shortArray12, (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long31 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) 'a', 13L, (int) (short) 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 10L + "'", long20 == 10L);
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray26);
        org.junit.Assert.assertArrayEquals(shortArray26, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02830");
        short[] shortArray6 = new short[] { (byte) -1, (byte) 10 };
        long long11 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray6, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.longToShortArray(53L, (int) (byte) 10, shortArray6, 100, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray(52, 97, shortArray6, (int) '5', (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 1L + "'", long11 == 1L);
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) -1, (short) 10 });
    }

    @Test
    public void test02831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02831");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray8, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short16 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, 48, (short) (byte) 1, 0, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, false });
    }

    @Test
    public void test02832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02832");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(10L, (int) '1', "h5000000000", 0, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02833");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27);
        int int33 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray27, (int) '4', 11, (int) (byte) 1, (int) (short) -1);
        byte byte38 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray27, (int) (byte) 0, (byte) 100, (int) (short) -1, (int) (byte) 0);
        short short43 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray27, (int) '8', (short) 1, 11, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte48 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray27, (int) (byte) 0, (byte) 100, (int) (short) 1, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 11 + "'", int33 == 11);
        org.junit.Assert.assertTrue("'" + byte38 + "' != '" + (byte) 100 + "'", byte38 == (byte) 100);
        org.junit.Assert.assertTrue("'" + short43 + "' != '" + (short) 1 + "'", short43 == (short) 1);
    }

    @Test
    public void test02834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02834");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 4, booleanArray3, 98, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 10 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, true, true });
    }

    @Test
    public void test02835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02835");
        int[] intArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray5 = org.apache.commons.lang3.Conversion.longToIntArray(8L, 0, intArray2, (int) (byte) -1, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02836");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray8, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 32, byteArray8, (int) (byte) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID24 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray22, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02837");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray8, (int) 'b', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 98 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02838");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 0, (long) (byte) -1, 0, (int) '0');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'd', (int) '1', byteArray7, (int) (short) 1, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + (-1L) + "'", long12 == (-1L));
    }

    @Test
    public void test02839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02839");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, 5, "h500000000000", (int) (byte) 100, (int) (short) 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h500000000000" + "'", str5, "h500000000000");
    }

    @Test
    public void test02840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02840");
        boolean[] booleanArray2 = null;
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 13, booleanArray2, 10487362, 0);
        org.junit.Assert.assertNull(booleanArray5);
    }

    @Test
    public void test02841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02841");
        short[] shortArray6 = new short[] { (byte) -1, (byte) 10 };
        long long11 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray6, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) '4', 0, shortArray6, 10487362, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray17 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 53, shortArray6, (int) '1', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 1L + "'", long11 == 1L);
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) -1, (short) 10 });
    }

    @Test
    public void test02842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02842");
        short[] shortArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray5 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'd', (int) (short) 0, shortArray2, (-1), 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02843");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray31, (-1), (int) (byte) 0);
        char char36 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray31, 0);
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray31);
        boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.shortToBinary((short) 100, (int) (byte) 10, booleanArray31, 8, (int) (byte) 0);
        char char42 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray40, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long47 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray40, (int) '4', (long) 32, 48, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertNotNull(booleanArray40);
        assertBooleanArrayEquals(booleanArray40, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char42 + "' != '" + '0' + "'", char42 == '0');
    }

    @Test
    public void test02844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02844");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) (byte) -1, byteArray9, (int) ' ', 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
    }

    @Test
    public void test02845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02845");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray31, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.longToBinary(17L, 0, booleanArray34, (int) (short) 257, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02846");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) (short) -1, (-1), (int) (byte) -1, (-1));
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) '0', (int) (byte) 100, shortArray12, (int) (byte) 100, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
    }

    @Test
    public void test02847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02847");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", (int) '2', 11, 11, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02848");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray28, (int) ' ', 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.longToByteArray((long) '1', 35, byteArray31, (int) '5', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 6, byteArray34, (int) (byte) 10, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02849");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((-1), (int) '4', "h500000000000", 13, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02850");
        int[] intArray13 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray13, 11, (int) (byte) 0);
        int[] intArray24 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray13, 100, 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', 52, intArray13, 10487362, 0);
        long long32 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 0, (long) '1', 4, (int) (byte) 1);
        long long37 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) '6', 35L, 53, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray40 = org.apache.commons.lang3.Conversion.longToIntArray((long) '5', 0, intArray13, 10, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 0L + "'", long18 == 0L);
        org.junit.Assert.assertNotNull(intArray21);
        org.junit.Assert.assertArrayEquals(intArray21, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray24);
        org.junit.Assert.assertArrayEquals(intArray24, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray27);
        org.junit.Assert.assertArrayEquals(intArray27, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 1553L + "'", long32 == 1553L);
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 35L + "'", long37 == 35L);
    }

    @Test
    public void test02851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02851");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray0, 6, 13, 35, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02852");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray5, (int) (byte) 0, (int) (byte) -1);
        int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray((long) 32, 10, intArray13, 48, 0);
        java.lang.Class<?> wildcardClass17 = intArray13.getClass();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray16);
        org.junit.Assert.assertArrayEquals(intArray16, new int[] { 100 });
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test02853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02853");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray3, (int) (byte) 100, 0);
        short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, 1, (short) (byte) 100, (int) (byte) 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int17 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, (int) (byte) 0, (int) 'a', (int) (short) 0, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 100 + "'", short12 == (short) 100);
    }

    @Test
    public void test02854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02854");
        java.util.UUID uUID2 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray9, 0, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray9, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray9, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) (byte) -1, byteArray9, 13, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02855");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 10 };
        long long9 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray12 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 0, (int) 'a', shortArray4, (int) 'b', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 1L + "'", long9 == 1L);
    }

    @Test
    public void test02856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02856");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h500000000000", 0, (long) 100, 50, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02857");
        int[] intArray7 = new int[] { (short) 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray7, (-1), (int) (short) -1);
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray7, (int) '8', 0);
        long long28 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) '8', (long) 50, 11, (int) (byte) -1);
        int[] intArray31 = org.apache.commons.lang3.Conversion.longToIntArray((long) 100, 0, intArray7, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long36 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray31, (int) (short) 257, (long) 100, (int) (short) 257, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10L + "'", long12 == 10L);
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 100L + "'", long20 == 100L);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 50L + "'", long28 == 50L);
        org.junit.Assert.assertNotNull(intArray31);
        org.junit.Assert.assertArrayEquals(intArray31, new int[] { 100 });
    }

    @Test
    public void test02858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02858");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, (int) (byte) 1, "3", 2, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02859");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 10 };
        long long9 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) '4', 0, shortArray4, 10487362, (int) (byte) 0);
        java.lang.Class<?> wildcardClass13 = shortArray4.getClass();
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 1L + "'", long9 == 1L);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test02860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02860");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, (int) (byte) 10, "h2300000000000", 6, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02861");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(0, 35, "h5000000000", (int) (short) 10, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02862");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID5 = null;
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID5, byteArray8, (int) '1', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray8, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray8, 0, 2);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray8, 32, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 0, (byte) 0 });
    }

    @Test
    public void test02863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02863");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            short short7 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, 50, (short) (byte) -1, 2, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '5' + "'", char2 == '5');
    }

    @Test
    public void test02864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02864");
        short[] shortArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray5 = org.apache.commons.lang3.Conversion.longToShortArray((long) '2', 32, shortArray2, (int) ' ', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02865");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray0, 35, (long) 'b', (int) ' ', (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02866");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 11, (byte) 10, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            short short21 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray7, 100, (short) (byte) 1, 50, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + byte12 + "' != '" + (byte) 10 + "'", byte12 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
    }

    @Test
    public void test02867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02867");
        short[] shortArray5 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long10 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray5, 52, (long) (short) 1, 11, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int15 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray5, 1, (int) (short) -1, (int) 'b', 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 1L + "'", long10 == 1L);
    }

    @Test
    public void test02868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02868");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray5, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 32, (long) 'b', (int) (short) 257, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 53 });
    }

    @Test
    public void test02869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02869");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray5, (int) (short) 1, 0);
        java.lang.Class<?> wildcardClass12 = intArray5.getClass();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 53 });
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test02870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02870");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(100L, (int) (short) 0, "h2300000000000", 11, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02871");
        short[] shortArray8 = new short[] {};
        int int13 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray8, (int) (short) 1, (int) (byte) 0);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray16, (int) (short) 100, 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray19, 1, (int) (byte) 0);
        int int32 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray27, 5, (int) (byte) -1, (int) '8', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray35 = org.apache.commons.lang3.Conversion.longToShortArray((long) (short) 10, 0, shortArray27, 2, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 2 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] {});
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] {});
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] {});
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 97 + "'", int24 == 97);
        org.junit.Assert.assertNotNull(shortArray27);
        org.junit.Assert.assertArrayEquals(shortArray27, new short[] {});
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
    }

    @Test
    public void test02872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02872");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", 97, (byte) 0, (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 0 + "'", byte5 == (byte) 0);
    }

    @Test
    public void test02873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02873");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 0, (long) (byte) 10, 11, (int) '2');
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) '1', byteArray7, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray15, 48, (short) (byte) -1, 11, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10L + "'", long12 == 10L);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
    }

    @Test
    public void test02874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02874");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29, 5);
        // The following exception was thrown during execution in test generation
        try {
            short short39 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray29, 10487362, (short) (byte) 1, 0, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
    }

    @Test
    public void test02875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02875");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray10, 5, (int) (short) 1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray27);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) (short) 0, booleanArray27, 50, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '1' + "'", char28 == '1');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
    }

    @Test
    public void test02876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02876");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(98, (int) (short) 257, "h500000000000", (int) (byte) -1, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02877");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray10, 5, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, (int) (byte) 10, booleanArray27, 97, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, true });
    }

    @Test
    public void test02878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02878");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray16, 48, 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.intToShortArray(32, 4, shortArray16, (int) (short) 100, (int) (short) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray(13, 32, shortArray16, 53, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, (int) (short) 0, shortArray33, (int) (short) -1, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 10L + "'", long24 == 10L);
        org.junit.Assert.assertNotNull(shortArray27);
        org.junit.Assert.assertArrayEquals(shortArray27, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray30);
        org.junit.Assert.assertArrayEquals(shortArray30, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test02879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02879");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit(49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 49");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02880");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, 98, "hi!", 5, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02881");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            byte byte7 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, (int) (short) 100, (byte) 0, 32, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'd' + "'", char2 == 'd');
    }

    @Test
    public void test02882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02882");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h0000000000", 13, (short) (byte) 1, 53, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02883");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 13, shortArray10, (int) '8', 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 1L + "'", long18 == 1L);
    }

    @Test
    public void test02884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02884");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 1, (short) (byte) 100, 35, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02885");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h0000000000", 0, (byte) 100, (int) (byte) 10, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02886");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 5, (int) (short) 0, "h500000000000", 4, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02887");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 257, (int) '2', "h5000000000", 13, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02888");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, 10487362, "3", (int) '1', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02889");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", (int) '4', (byte) 10, (int) (short) 0, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02890");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("h2300000000000", (int) (byte) -1, (short) 0, (int) (short) 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 0 + "'", short5 == (short) 0);
    }

    @Test
    public void test02891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02891");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] {};
        byte[] byteArray6 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray3, (int) (short) -1, (int) (byte) 0);
        long long11 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, 0, (long) (byte) 10, 11, (int) '2');
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray6, 13, 0);
        short short19 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) 'd', (short) 10, (int) (short) 0, 0);
        java.lang.Class<?> wildcardClass20 = byteArray6.getClass();
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10L + "'", long11 == 10L);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertTrue("'" + short19 + "' != '" + (short) 10 + "'", short19 == (short) 10);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test02892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02892");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(54L, 2, "h500000000000", (int) '5', 8);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 53 out of bounds for length 13");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02893");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, 1, 11, 48, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02894");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) 'b', (int) 'b', "3", 48, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02895");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 1, (int) (short) -1, "3", (int) '2', (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02896");
        byte[] byteArray18 = new byte[] { (byte) 10, (byte) 0 };
        int int23 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray18, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray18, 0, (int) (short) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray26, (int) '2', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray26, (int) 'a', (int) (byte) 0);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray32, 13, (int) (short) -1);
        int int40 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray32, 0, (int) ' ', 97, 0);
        byte[] byteArray43 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray32, 97, (-1));
        byte[] byteArray46 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray43, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray49 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', (int) (short) 1, byteArray43, 100, (int) (byte) 0);
        byte[] byteArray52 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '#', byteArray49, 100, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short57 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray49, 5, (short) 257, (-1), 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 32 + "'", int40 == 32);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02897");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, (int) '0', "3", 11, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02898");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (byte) 1, booleanArray3, 5, (-1));
        // The following exception was thrown during execution in test generation
        try {
            char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
    }

    @Test
    public void test02899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02899");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, (int) '4', "3", (int) 'b', 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02900");
        short[] shortArray7 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long12 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 52, (long) (short) 1, 11, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) -1, shortArray7, (int) 'a', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 1L + "'", long12 == 1L);
    }

    @Test
    public void test02901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02901");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0(11);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'd' + "'", char1 == 'd');
    }

    @Test
    public void test02902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02902");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) '1', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray9, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray9, 0, 2);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(10L, (int) (short) 1, byteArray9, (int) '6', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 54 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 0, (byte) 0 });
    }

    @Test
    public void test02903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02903");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, 50, "h500000000000", (-1), (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02904");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray8, 10, (int) (short) -1);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            int int17 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, 6, (int) (short) 1, 10487362, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '5' + "'", char12 == '5');
    }

    @Test
    public void test02905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02905");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 1, (int) (short) 1, byteArray12, 4, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
    }

    @Test
    public void test02906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02906");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(4L, (int) (byte) 0, byteArray5, 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, 4, 35, (int) (short) -1, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02907");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray15, (int) '1', (int) (byte) -1);
        int int23 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray18, (int) ' ', (int) '2', (int) '6', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 0, (int) (short) 257, shortArray18, (int) 'b', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 50 + "'", int23 == 50);
    }

    @Test
    public void test02908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02908");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('0');
        java.lang.Class<?> wildcardClass2 = booleanArray1.getClass();
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, false });
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test02909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02909");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 4);
        // The following exception was thrown during execution in test generation
        try {
            short short25 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, (int) '4', (short) (byte) 10, 0, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + byte18 + "' != '" + (byte) 1 + "'", byte18 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '1' + "'", char20 == '1');
    }

    @Test
    public void test02910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02910");
        byte[] byteArray2 = new byte[] { (byte) 10, (byte) 0 };
        int int7 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray2, (int) (short) 100, (long) '#', (int) (byte) -1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID14 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray2, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 35L + "'", long12 == 35L);
    }

    @Test
    public void test02911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02911");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h2300000000000", 48, 17L, (int) (short) 1, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02912");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, (int) (byte) 0, "h5000000000", (int) '6', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02913");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        long long11 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray5, (int) 'd', 100L, 0, 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray5, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.intToBinary(8, 52, booleanArray5, 6, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 100L + "'", long11 == 100L);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'b' + "'", char12 == 'b');
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { true, false, true, true });
    }

    @Test
    public void test02914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02914");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 4, (int) '5', "h2300000000000", (int) '5', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02915");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('a');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, (int) '#', booleanArray3, 4, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'a' + "'", char4 == 'a');
    }

    @Test
    public void test02916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02916");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 10487362, 10, (int) (short) 0, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10487362 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'b' + "'", char12 == 'b');
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'b' + "'", char13 == 'b');
    }

    @Test
    public void test02917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02917");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, (int) 'd', booleanArray3, (int) (short) 1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
    }

    @Test
    public void test02918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02918");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray10, 10, (int) (short) -1);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) -1, 53, booleanArray10, (int) '#', 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '4' + "'", char22 == '4');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
    }

    @Test
    public void test02919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02919");
        int[] intArray7 = new int[] { (short) 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray7, (-1), (int) (short) -1);
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray7, (int) '8', 0);
        long long28 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) '8', (long) 50, 11, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray31 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 100, 53, intArray7, 2, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10L + "'", long12 == 10L);
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 100L + "'", long20 == 100L);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 50L + "'", long28 == 50L);
    }

    @Test
    public void test02920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02920");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray4, 0, (int) (short) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 10, 0L, 52, (int) (byte) -1);
        int int22 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, 11, 4, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short27 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) '6', (short) (byte) -1, (int) (short) -1, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 0L + "'", long17 == 0L);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 4 + "'", int22 == 4);
    }

    @Test
    public void test02921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02921");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(4L, (int) (byte) 0, byteArray5, 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long26 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray21, 97, 1L, (int) '#', 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02922");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        long long37 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray29, (int) '5', (long) 5, 0, 0);
        java.lang.Class<?> wildcardClass38 = booleanArray29.getClass();
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 5L + "'", long37 == 5L);
        org.junit.Assert.assertNotNull(wildcardClass38);
    }

    @Test
    public void test02923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02923");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 0, 50, 8, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
    }

    @Test
    public void test02924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02924");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) 'd', (byte) 0, 13, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02925");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray(10487362L, (int) 'd', intArray8, 0, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { 53 });
    }

    @Test
    public void test02926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02926");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h500000000000", 10, (short) (byte) 0, 10487362, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02927");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, 0, "h2300000000000", 11, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02928");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 0, (long) (byte) -1, 0, (int) '0');
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 0, 11, 11, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(10487362, 98, byteArray7, (int) (short) 100, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + (-1L) + "'", long12 == (-1L));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 11 + "'", int17 == 11);
    }

    @Test
    public void test02929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02929");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray5, (int) (byte) 0, (int) (byte) -1);
        int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray(0L, 0, intArray13, (int) '4', (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'd', 32L, (int) (short) 257, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray16);
        org.junit.Assert.assertArrayEquals(intArray16, new int[] { 100 });
    }

    @Test
    public void test02930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02930");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        long long7 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, (int) 'd', 100L, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, (int) '2', (short) 100, (int) '8', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'b' + "'", char2 == 'b');
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
    }

    @Test
    public void test02931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02931");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 5);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray10, 98, (int) (byte) 0);
        short short30 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray10, 0, (short) (byte) 1, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (short) 10, booleanArray10, 10, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '0' + "'", char17 == '0');
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 100L + "'", long22 == 100L);
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + short30 + "' != '" + (short) 1 + "'", short30 == (short) 1);
    }

    @Test
    public void test02932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02932");
        java.util.UUID uUID0 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray9, 0, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray9, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 32, byteArray9, (int) (byte) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray23, (int) (short) 257, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02933");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(35, (int) (byte) 1, "hi!", 49, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 49 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02934");
        java.util.UUID uUID0 = null;
        byte[] byteArray2 = new byte[] { (byte) -1 };
        long long7 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray2, 35, 0L, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray10 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray2, 5, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) -1 });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test02935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02935");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, (int) '4', "h2300000000000", 10487362, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02936");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray26, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) (short) 1, byteArray26, 5, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02937");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) '8', (short) 1, (int) '4', 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 1 + "'", short12 == (short) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '4' + "'", char13 == '4');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
    }

    @Test
    public void test02938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02938");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray2, 52, (int) (byte) 0);
        short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID22 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray2, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 0 + "'", short12 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) 0 + "'", short20 == (short) 0);
    }

    @Test
    public void test02939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02939");
        short[] shortArray8 = new short[] {};
        int int13 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray8, (int) (short) 1, (int) (byte) 0);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray16, (int) (short) 100, 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray19, 1, (int) (byte) 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray27, (int) '0', (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int35 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray30, 1, (int) '2', 35, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] {});
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] {});
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] {});
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 97 + "'", int24 == 97);
        org.junit.Assert.assertNotNull(shortArray27);
        org.junit.Assert.assertArrayEquals(shortArray27, new short[] {});
        org.junit.Assert.assertNotNull(shortArray30);
        org.junit.Assert.assertArrayEquals(shortArray30, new short[] {});
    }

    @Test
    public void test02940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02940");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray34);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray34);
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        char char38 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray41 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 4, booleanArray34, (int) (byte) -1, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '2' + "'", char38 == '2');
    }

    @Test
    public void test02941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02941");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray31, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.longToBinary(0L, 100, booleanArray34, (int) (byte) 1, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test02942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02942");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("h2300000000000", (int) (short) -1, (long) '5', (-1), (-1));
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 53L + "'", long5 == 53L);
    }

    @Test
    public void test02943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02943");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", (int) '1', (short) -1, 49, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
    }

    @Test
    public void test02944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02944");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray0, (int) '8', (byte) 10, 6, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02945");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            int int23 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) (short) -1, 35, 0, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '2' + "'", char18 == '2');
    }

    @Test
    public void test02946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02946");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, (int) (byte) -1, "h2300000000000", (int) (short) -1, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02947");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray7, 0, 2);
        // The following exception was thrown during execution in test generation
        try {
            long long31 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray26, (int) (short) 0, (long) 5, (int) (byte) 0, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 2 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 0, (byte) 0 });
    }

    @Test
    public void test02948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02948");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h0000000000", 4, (short) 100, (int) (byte) 0, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02949");
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 48, byteArray2, 8, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02950");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit((int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 257");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02951");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 10 };
        long long9 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray12 = org.apache.commons.lang3.Conversion.longToShortArray((long) ' ', 10, shortArray4, 0, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 1L + "'", long9 == 1L);
    }

    @Test
    public void test02952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02952");
        int[] intArray9 = new int[] { (short) 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray9, (-1), (int) (short) -1);
        long long22 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray9, (int) '8', 0);
        long long30 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) '8', (long) 50, 11, (int) (byte) -1);
        int[] intArray33 = org.apache.commons.lang3.Conversion.longToIntArray((long) 100, 0, intArray9, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray36 = org.apache.commons.lang3.Conversion.longToIntArray((long) 1, 1, intArray9, (int) (byte) 100, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10L + "'", long14 == 10L);
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 100L + "'", long22 == 100L);
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertArrayEquals(intArray25, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long30 + "' != '" + 50L + "'", long30 == 50L);
        org.junit.Assert.assertNotNull(intArray33);
        org.junit.Assert.assertArrayEquals(intArray33, new int[] { 100 });
    }

    @Test
    public void test02953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02953");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(0, (int) 'b', "h5000000000", (int) '5', 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02954");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, (int) '5', "3", (int) (byte) 10, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02955");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        int int30 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (-1), (int) '4', 4, (int) (short) -1);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 0, (int) '8', booleanArray10, (int) (byte) 0, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 52 + "'", int30 == 52);
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
    }

    @Test
    public void test02956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02956");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(2, 0, "3", (int) '5', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02957");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h500000000000", 97, (byte) 0, 98, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02958");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray15, (int) '1', (int) (byte) -1);
        int int23 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray18, (int) ' ', (int) '2', (int) '6', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.intToShortArray(49, (int) (short) 257, shortArray18, (int) 'b', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 50 + "'", int23 == 50);
    }

    @Test
    public void test02959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02959");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 100, (int) '6', "hi!", 2, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test02960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02960");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        int int26 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 11, (int) 'a', (int) '0', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 97 + "'", int26 == 97);
    }

    @Test
    public void test02961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02961");
        boolean[] booleanArray2 = null;
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (short) 0, booleanArray2, 35, 0);
        org.junit.Assert.assertNull(booleanArray5);
    }

    @Test
    public void test02962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02962");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.longToBinary(100L, 0, booleanArray8, (int) 'd', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
    }

    @Test
    public void test02963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02963");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray10, 0, (int) (short) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray30);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray30, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            long long38 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray30, (int) (short) 10, (long) 'd', 10487362, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '8' + "'", char27 == '8');
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '8' + "'", char33 == '8');
    }

    @Test
    public void test02964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02964");
        byte[] byteArray18 = new byte[] { (byte) 10, (byte) 0 };
        int int23 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray18, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray18, 0, (int) (short) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray26, (int) '2', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray26, (int) 'a', (int) (byte) 0);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray32, 13, (int) (short) -1);
        int int40 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray32, 0, (int) ' ', 97, 0);
        byte[] byteArray43 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray32, 97, (-1));
        byte[] byteArray46 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray43, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray49 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', (int) (short) 1, byteArray43, 100, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray52 = org.apache.commons.lang3.Conversion.longToByteArray(54307L, 32, byteArray49, 5, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 32 + "'", int40 == 32);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02965");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) '#', (int) (byte) 1, intArray8, (int) 'a', (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { 53 });
    }

    @Test
    public void test02966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02966");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(8, (int) '4', "", (int) 'b', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02967");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", (int) (short) 1, (long) (short) 1, 0, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02968");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 100, (long) '#', (int) (byte) -1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 100, (int) (short) 1, byteArray4, (int) 'a', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 35L + "'", long14 == 35L);
    }

    @Test
    public void test02969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02969");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        short short32 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray27, (int) (byte) 10, (short) (byte) -1, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char34 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 54 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + short32 + "' != '" + (short) -1 + "'", short32 == (short) -1);
    }

    @Test
    public void test02970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02970");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 10, 0, "h500000000000", 97, (int) (short) -1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h500000000000" + "'", str5, "h500000000000");
    }

    @Test
    public void test02971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02971");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("hi!", 2, (short) (byte) 0, 0, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02972");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('1');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '1' + "'", char2 == '1');
    }

    @Test
    public void test02973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02973");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            short short8 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, (-1), (short) (byte) 1, (int) (short) 257, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'd' + "'", char2 == 'd');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + 'd' + "'", char3 == 'd');
    }

    @Test
    public void test02974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02974");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray14, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray((long) 0, 10, shortArray17, (int) (byte) 0, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] {});
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] {});
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] {});
    }

    @Test
    public void test02975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02975");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        byte byte32 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray27, 32, (byte) 100, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long37 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray27, (int) (byte) 100, (long) (short) 100, 0, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte32 + "' != '" + (byte) 100 + "'", byte32 == (byte) 100);
    }

    @Test
    public void test02976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02976");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 11, (byte) 10, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long19 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray7, 8, 0L, 4, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 8 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + byte12 + "' != '" + (byte) 10 + "'", byte12 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
    }

    @Test
    public void test02977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02977");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h0000000000", (int) (short) 10, 50, (int) (short) -1, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02978");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("3", 48, (int) (short) 100, (int) (short) -1, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 48 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02979");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID2 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray0, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02980");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("h500000000000", (int) (byte) 100, (long) 2, (int) '5', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 2L + "'", long5 == 2L);
    }

    @Test
    public void test02981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02981");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray0, (int) '1', (short) (byte) 100, 1, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02982");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray5, (int) (byte) 0, (int) (byte) -1);
        int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray(0L, 0, intArray13, (int) '4', (int) (short) -1);
        long long21 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 97, (long) 97, (int) 'b', (int) (byte) -1);
        long long26 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) '6', 6L, (int) (short) -1, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long31 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'd', (long) (byte) -1, 10487362, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray16);
        org.junit.Assert.assertArrayEquals(intArray16, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long21 + "' != '" + 97L + "'", long21 == 97L);
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 6L + "'", long26 == 6L);
    }

    @Test
    public void test02983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02983");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=5");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'a' + "'", char2 == 'a');
    }

    @Test
    public void test02984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02984");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('a');
        // The following exception was thrown during execution in test generation
        try {
            short short6 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, 0, (short) (byte) 100, (int) '5', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
    }

    @Test
    public void test02985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02985");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h0000000000", (int) (short) 10, 5L, (int) (byte) 0, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02986");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, (int) (short) 0, booleanArray3, (int) 'd', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'd' + "'", char4 == 'd');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'b' + "'", char5 == 'b');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'd' + "'", char6 == 'd');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'b' + "'", char7 == 'b');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'd' + "'", char8 == 'd');
    }

    @Test
    public void test02987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02987");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        long long19 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, (int) (short) 10, 0L, 52, (int) (byte) -1);
        int int24 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, 11, 4, (int) '4', 0);
        int int29 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) '1', (int) 'd', (int) (short) -1, 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) (short) 1, byteArray6, 48, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID34 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray32, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long19 + "' != '" + 0L + "'", long19 == 0L);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 4 + "'", int24 == 4);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 100 + "'", int29 == 100);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test02988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02988");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) 10, (int) (short) 1, "", 10, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02989");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) -1, 10, "", 35, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02990");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, (int) '2', intArray11, (int) (byte) -1, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray(5L, (int) '8', intArray11, (int) 'a', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 0L + "'", long16 == 0L);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray22);
        org.junit.Assert.assertArrayEquals(intArray22, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test02991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02991");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('1');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.longToBinary(8L, (int) 'a', booleanArray3, (int) (byte) 1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false, true });
    }

    @Test
    public void test02992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02992");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray34);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray34);
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        char char38 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray41 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 1, booleanArray34, 2, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 52 + "'", int24 == 52);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '2' + "'", char38 == '2');
    }

    @Test
    public void test02993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02993");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '2' + "'", char9 == '2');
    }

    @Test
    public void test02994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02994");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, (int) '4', "", (int) '6', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02995");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h2300000000000", 48, (byte) 1, (int) (byte) 100, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02996");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h0000000000", (int) 'd', 52, (int) (short) -1, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02997");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray9, 0, (long) (byte) 10, 11, (int) '2');
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) '1', byteArray9, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', (int) (short) 0, byteArray17, (int) '0', (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10L + "'", long14 == 10L);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
    }

    @Test
    public void test02998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02998");
        short[] shortArray5 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long10 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray5, 52, (long) (short) 1, 11, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long15 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray5, 0, (long) 0, (-1), 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 1L + "'", long10 == 1L);
    }

    @Test
    public void test02999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test02999");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray17, (int) '1', (int) (byte) -1);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray20, (int) (short) 1, (-1));
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray20, (int) (byte) 1, (int) (short) -1);
        long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray31, 100, (long) 49, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int41 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray31, 0, (int) ' ', (int) '2', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray20);
        org.junit.Assert.assertArrayEquals(shortArray20, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 50 + "'", int25 == 50);
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 49L + "'", long36 == 49L);
    }

    @Test
    public void test03000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest5.test03000");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("hi!", (int) (byte) 1, 100, 32, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }
}

