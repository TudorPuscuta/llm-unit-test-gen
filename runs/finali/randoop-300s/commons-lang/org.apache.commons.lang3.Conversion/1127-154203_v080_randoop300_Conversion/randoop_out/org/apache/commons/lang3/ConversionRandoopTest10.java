package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ConversionRandoopTest10 {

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
    public void test05001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05001");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 0);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            char char34 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: -1 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '1' + "'", char27 == '1');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '4' + "'", char30 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '1' + "'", char31 == '1');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '4' + "'", char32 == '4');
    }

    @Test
    public void test05002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05002");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 48, booleanArray7, (int) (byte) 0, (int) (byte) 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) '0', booleanArray14, (int) '2', (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'b' + "'", char15 == 'b');
    }

    @Test
    public void test05003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05003");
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
            long long45 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray34, (int) (byte) 100, (long) 10, (int) (byte) 100, 52);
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
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertNotNull(booleanArray40);
        assertBooleanArrayEquals(booleanArray40, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05004");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        short short28 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, 13, (short) 100, 13, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'd', 6, byteArray7, (int) (byte) 10, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + short28 + "' != '" + (short) 100 + "'", short28 == (short) 100);
    }

    @Test
    public void test05005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05005");
        short[] shortArray2 = new short[] {};
        int int7 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray2, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray10 = org.apache.commons.lang3.Conversion.longToShortArray(10487362L, (int) (short) 0, shortArray2, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long15 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray2, 32, (long) 6, (int) (byte) 10, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] {});
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] {});
    }

    @Test
    public void test05006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05006");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('6');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            byte byte7 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, 98, (byte) 100, 0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, true, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '6' + "'", char2 == '6');
    }

    @Test
    public void test05007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05007");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray14, 48, 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(98L, (int) (short) 0, shortArray25, 0, (int) (byte) 0);
        long long33 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray28, 99, (long) (byte) -1, (int) 'c', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.intToShortArray(0, 6, shortArray28, (int) (byte) 10, 48);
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
        org.junit.Assert.assertTrue("'" + long33 + "' != '" + (-1L) + "'", long33 == (-1L));
    }

    @Test
    public void test05008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05008");
        java.util.UUID uUID0 = null;
        byte[] byteArray9 = new byte[] {};
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short19 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray9, 52, (int) (byte) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray22, 0, (int) (short) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.longToByteArray((long) 53, 49, byteArray25, 32, (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(98L, (-1), byteArray28, 35, (-1));
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray34 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray31, 35, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) -1 + "'", short14 == (short) -1);
        org.junit.Assert.assertTrue("'" + short19 + "' != '" + (short) 0 + "'", short19 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
    }

    @Test
    public void test05009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05009");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(50, (-1), byteArray16, 98, (int) (byte) 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray16, 13, (short) (byte) 100, (int) '#', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) '0', byteArray16, 0, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + short24 + "' != '" + (short) 100 + "'", short24 == (short) 100);
    }

    @Test
    public void test05010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05010");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('c');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.intToBinary((int) '0', (int) (byte) 100, booleanArray3, 6, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, true, true });
    }

    @Test
    public void test05011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05011");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) '1', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray9, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray9, 0, 2);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray((-1L), 6, byteArray28, 6, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int36 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray28, 1, (int) (short) 0, 97, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test05012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05012");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long29 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray6, 10, (int) (short) 0);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 5, byteArray32, (int) (short) 0, (int) (byte) 0);
        short short40 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray32, 100, (short) 1, 8, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID42 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray32, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertTrue("'" + short40 + "' != '" + (short) 1 + "'", short40 == (short) 1);
    }

    @Test
    public void test05013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05013");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray2, 52, (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray15, 0, 1553L, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray15, (int) (byte) 100, 9223372034707619872L, 10, (int) '6');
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
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 1553L + "'", long20 == 1553L);
    }

    @Test
    public void test05014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05014");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('4');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 10 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
    }

    @Test
    public void test05015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05015");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) (short) 100, byteArray26, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int37 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray32, 0, (int) (byte) 10, 97, 11);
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
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05016");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray10, (int) 'b', (int) (byte) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 10, booleanArray10, 0, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray23, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 8 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05017");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", 97, (long) 2, 50, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05018");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', (int) '8', booleanArray12, (int) 'b', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.intToBinary(53, (int) (short) 0, booleanArray32, (int) (short) 257, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 257 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    }

    @Test
    public void test05019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05019");
        int[] intArray11 = new int[] { (short) 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray11, (-1), (int) (short) -1);
        long long24 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray11, (int) '8', 0);
        long long32 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) '8', (long) 50, 11, (int) (byte) -1);
        int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) 100, 0, intArray11, (int) '4', 0);
        int[] intArray38 = org.apache.commons.lang3.Conversion.longToIntArray(52L, 4, intArray11, 52, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray41 = org.apache.commons.lang3.Conversion.longToIntArray((long) 53, 0, intArray38, 257, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 10L + "'", long16 == 10L);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 100L + "'", long24 == 100L);
        org.junit.Assert.assertNotNull(intArray27);
        org.junit.Assert.assertArrayEquals(intArray27, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 50L + "'", long32 == 50L);
        org.junit.Assert.assertNotNull(intArray35);
        org.junit.Assert.assertArrayEquals(intArray35, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray38);
        org.junit.Assert.assertArrayEquals(intArray38, new int[] { 100 });
    }

    @Test
    public void test05020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05020");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray11, 100, 0);
        int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) (-1), (int) (byte) 10, intArray22, 2, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            long long30 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray25, (int) 'a', 0L, 10, 53);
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
    }

    @Test
    public void test05021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05021");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 99, 8, booleanArray10, (int) '0', 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '0' + "'", char25 == '0');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
    }

    @Test
    public void test05022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05022");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray12, 0, (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) 'd', booleanArray12, 48, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '4' + "'", char34 == '4');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '4' + "'", char35 == '4');
    }

    @Test
    public void test05023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05023");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        long long19 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, (int) (short) 10, 0L, 52, (int) (byte) -1);
        int int24 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, 11, 4, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) '4', 98, byteArray6, 10487362, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
    }

    @Test
    public void test05024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05024");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        short short30 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, (int) '0', (short) (byte) -1, 35, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte35 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 98, (byte) -1, 49, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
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
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
        org.junit.Assert.assertTrue("'" + short30 + "' != '" + (short) -1 + "'", short30 == (short) -1);
    }

    @Test
    public void test05025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05025");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 100, (long) '#', (int) (byte) -1, (int) (short) -1);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 10, 11, byteArray4, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID19 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray17, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
    public void test05026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05026");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, (int) ' ', "23000000000", 0, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05027");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.intToShortArray(32, (int) '2', shortArray14, (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 1, 32, shortArray28, (int) (short) 100, (int) 'a');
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
    public void test05028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05028");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray34);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray34);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.intToBinary(5, 12, booleanArray34, (int) '6', (int) ' ');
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
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
    }

    @Test
    public void test05029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05029");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray10, 10, (int) (short) -1);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary((-1), 11, booleanArray10, (int) (short) 100, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
    }

    @Test
    public void test05030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05030");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) 'b', 0L, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'b', (int) ' ', byteArray7, (int) (short) 257, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 100L + "'", long12 == 100L);
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 0L + "'", long17 == 0L);
    }

    @Test
    public void test05031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05031");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h2300000000000", (int) '8', (short) -1, (int) (short) -1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05032");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '1', (int) (short) 0, "h500000000000", 0, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05033");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.longToByteArray(1553L, 98, byteArray4, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray12, 257, (long) 49, 100, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
    public void test05034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05034");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        java.util.UUID uUID8 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID8, byteArray11, (int) '1', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray11, (int) '2', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray11, 0, 2);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.intToByteArray((int) '4', (-1), byteArray11, (int) '1', (int) (byte) -1);
        byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray33, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray39 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray36, 6, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 0, (byte) 0 });
    }

    @Test
    public void test05035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05035");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, 6, "h5000000000", 100, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05036");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray9, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) 'd', byteArray9, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (-1), byteArray9, 0, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 100L + "'", long14 == 100L);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
    }

    @Test
    public void test05037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05037");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5, 2);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.longToBinary((long) 'c', (int) '1', booleanArray5, 3, (-1));
        // The following exception was thrown during execution in test generation
        try {
            char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray15, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + '1' + "'", char11 == '1');
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '4' + "'", char12 == '4');
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { false, true, false, false });
    }

    @Test
    public void test05038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05038");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray12, 98, (long) '2', 0, (int) (short) -1);
        short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray12, 48, (short) (byte) 100, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) -16, (int) '8', byteArray12, 0, 13);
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
        org.junit.Assert.assertTrue("'" + short22 + "' != '" + (short) 100 + "'", short22 == (short) 100);
    }

    @Test
    public void test05039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05039");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -1, (int) '4', "h5000000000", 4, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05040");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        short short14 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray5, (int) '8', (short) 1, (int) '4', 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5, (int) (byte) 1);
        char char21 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary(100, 50, booleanArray5, 4, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 1 + "'", short14 == (short) 1);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '4' + "'", char17 == '4');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
    }

    @Test
    public void test05041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05041");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray19, (int) '1', (int) (byte) -1);
        int int27 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray22, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray22, (int) (short) 1, (-1));
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray22, (int) (byte) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray(24L, (int) '5', shortArray33, (int) 'b', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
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
    public void test05042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05042");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '4', 6, "h5000000000", 8, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05043");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) '0', booleanArray5, (int) 'b', 0);
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray5, 35, (byte) 100, 1, (int) (byte) -16);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 100 + "'", byte17 == (byte) 100);
    }

    @Test
    public void test05044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05044");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray19, 0, (int) (short) 0);
        int int27 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray19, 0, (int) (short) 100, 52, 5);
        long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray19, 0, (long) 53, 1, (int) (short) -1);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.intToByteArray(0, 5, byteArray19, (int) 'b', 0);
        int int40 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray35, 0, 8, 49, 50);
        // The following exception was thrown during execution in test generation
        try {
            long long45 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray35, 52, 8L, 49, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) -1 + "'", short11 == (short) -1);
        org.junit.Assert.assertTrue("'" + short16 + "' != '" + (short) 0 + "'", short16 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 100 + "'", int27 == 100);
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 53L + "'", long32 == 53L);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 8 + "'", int40 == 8);
    }

    @Test
    public void test05045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05045");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray10 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray7, 97, 0);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray10, 10, (int) (short) -1);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray13, 0, (int) (short) 100, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) 'd', booleanArray13, 98, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 100 + "'", int18 == 100);
    }

    @Test
    public void test05046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05046");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long29 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray6, 10, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.longToByteArray((long) 32, (int) '8', byteArray6, 257, (int) '0');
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
    public void test05047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05047");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, 100, (short) 100, 10487362, (int) (short) 100);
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
    public void test05048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05048");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27);
        int int33 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray27, (int) '4', 11, (int) (byte) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long38 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray27, (int) (short) 0, (long) (short) 1, (int) ' ', 98);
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
    }

    @Test
    public void test05049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05049");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("3", 0, (short) 10, 98, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05050");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray12, 0, (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32, 4);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -1, (-1), booleanArray32, 50, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '4' + "'", char33 == '4');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
    }

    @Test
    public void test05051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05051");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", (int) (short) 1, (long) 100, 12, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05052");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 11, (byte) 10, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 4");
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
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
    }

    @Test
    public void test05053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05053");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray7, (-1), (int) (byte) 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray10, 98, (long) '2', 0, (int) (short) -1);
        short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray10, 48, (short) (byte) 100, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID22 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray10, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 50L + "'", long15 == 50L);
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) 100 + "'", short20 == (short) 100);
    }

    @Test
    public void test05054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05054");
        java.util.UUID uUID0 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray21, (int) 'a', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray27, (int) ' ', 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray((long) '1', 35, byteArray30, (int) '5', 0);
        byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray33, (int) (byte) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray33, (int) (short) 257, (long) 0, 0, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05055");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000000000000", 32, (byte) -1, 4, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05056");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray3, 97, 0);
        int int11 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, (int) (byte) -16, (int) (short) 0, (int) (short) 0, (int) (short) 0);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test05057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05057");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray21, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray((long) 53, 49, byteArray24, 32, (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray(98L, (-1), byteArray27, 35, (-1));
        short short35 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray30, 0, (short) (byte) -1, 6, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            int int40 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray30, (int) (short) 10, (int) (byte) 10, 32, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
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
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertTrue("'" + short35 + "' != '" + (short) -1 + "'", short35 == (short) -1);
    }

    @Test
    public void test05058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05058");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5, 2);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary((int) '5', 10487362, booleanArray5, 0, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + '1' + "'", char11 == '1');
    }

    @Test
    public void test05059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05059");
        byte[] byteArray2 = new byte[] { (byte) 10, (byte) 0 };
        int int7 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, 0, 12, 257, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test05060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05060");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        long long26 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, 52, 54307L, (int) '8', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            byte byte32 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) '6', (byte) 0, 49, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 54307L + "'", long26 == 54307L);
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '0' + "'", char27 == '0');
    }

    @Test
    public void test05061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05061");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        int int17 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) (short) 100, (int) (short) 1, 4, (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'b' + "'", char12 == 'b');
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 1 + "'", int17 == 1);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'b' + "'", char18 == 'b');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + 'b' + "'", char19 == 'b');
    }

    @Test
    public void test05062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05062");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray10, 48, 0);
        long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 10487362, 6L, 3, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int31 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 99, 98, (int) '5', (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 6L + "'", long26 == 6L);
    }

    @Test
    public void test05063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05063");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25);
        // The following exception was thrown during execution in test generation
        try {
            long long31 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray25, 53, (long) 35, (int) 'b', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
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
    public void test05064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05064");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray4, 0, (int) (short) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 10, 0L, 52, (int) (byte) -1);
        int int22 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, 11, 4, (int) '4', 0);
        int int27 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) '1', (int) 'd', (int) (short) -1, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID29 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray4, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 100 + "'", int27 == 100);
    }

    @Test
    public void test05065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05065");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) (short) 0, booleanArray34, (int) '0', (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long44 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray34, 49, 1553L, 53, (int) '5');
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
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '2' + "'", char36 == '2');
        org.junit.Assert.assertNotNull(booleanArray39);
        assertBooleanArrayEquals(booleanArray39, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05066");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", (int) (byte) 10, 0, 8, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05067");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID2 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray0, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05068");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(1553L, 98, byteArray6, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 50, byteArray6, (int) ' ', (int) (short) 1);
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
    public void test05069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05069");
        int[] intArray13 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray13, 11, (int) (byte) 0);
        int[] intArray24 = org.apache.commons.lang3.Conversion.longToIntArray(49L, (int) 'a', intArray13, 0, 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 1, 10, intArray13, (int) '8', 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray30 = org.apache.commons.lang3.Conversion.longToIntArray(0L, 10487362, intArray27, 257, (int) '4');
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
    }

    @Test
    public void test05070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05070");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.shortToBinary((short) 0, (int) (short) 10, booleanArray31, 6, (int) (byte) 0);
        char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray37, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte44 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray37, 98, (byte) 0, (int) '2', 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
        org.junit.Assert.assertNotNull(booleanArray37);
        assertBooleanArrayEquals(booleanArray37, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '2' + "'", char39 == '2');
    }

    @Test
    public void test05071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05071");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray11, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray(13L, 3, intArray22, (int) (byte) -16, 53);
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
    public void test05072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05072");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray10, (int) '1', 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 32, 0, booleanArray10, 2, 2);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            char char35 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 54 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
    }

    @Test
    public void test05073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05073");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) -1, (int) 'c', "h2300000000000", 8, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05074");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, 3, "h5000000000", 100, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05075");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray16, (int) '2', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray16, (int) 'b', 0);
        short short27 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray16, (int) (byte) 1, (short) (byte) 100, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray16, 52, (long) 49, (int) (byte) 10, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + short27 + "' != '" + (short) 100 + "'", short27 == (short) 100);
    }

    @Test
    public void test05076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05076");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte27 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 35, (byte) -16, (int) '2', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '4' + "'", char22 == '4');
    }

    @Test
    public void test05077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05077");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000000000000", 53, (short) (byte) -1, (int) '#', 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05078");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 100, booleanArray13, (int) (short) 1, 0);
        int int21 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray13, 1, 50, (int) ' ', (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        // The following exception was thrown during execution in test generation
        try {
            int int27 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray13, (int) (byte) 0, (int) '4', 13, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 50 + "'", int21 == 50);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + 'b' + "'", char22 == 'b');
    }

    @Test
    public void test05079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05079");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 32, booleanArray8, 98, (int) (short) 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray24);
        // The following exception was thrown during execution in test generation
        try {
            short short30 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray24, (int) (short) 0, (short) 257, 100, (int) 'd');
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
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
    }

    @Test
    public void test05080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05080");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("23000000000", 10, 0L, 53, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
    }

    @Test
    public void test05081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05081");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray8, (int) 'b', (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=35");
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
    }

    @Test
    public void test05082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05082");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('1');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, 2);
        // The following exception was thrown during execution in test generation
        try {
            char char7 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 12 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '8' + "'", char2 == '8');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '1' + "'", char3 == '1');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '2' + "'", char5 == '2');
    }

    @Test
    public void test05083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05083");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, 2, "", (int) '5', 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05084");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, (int) 'd', (byte) -16, 0, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'b' + "'", char13 == 'b');
    }

    @Test
    public void test05085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05085");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 2, (int) (short) 257, "h5000000000", 0, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05086");
        java.util.UUID uUID0 = null;
        byte[] byteArray11 = new byte[] {};
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray11, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short21 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray11, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray11, 52, (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray24, 0, (int) (short) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray((long) 53, 49, byteArray27, 32, (int) (byte) 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray(98L, (-1), byteArray30, 35, (-1));
        byte[] byteArray36 = org.apache.commons.lang3.Conversion.longToByteArray((long) 100, 48, byteArray33, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray39 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray33, 6, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertTrue("'" + short16 + "' != '" + (short) -1 + "'", short16 == (short) -1);
        org.junit.Assert.assertTrue("'" + short21 + "' != '" + (short) 0 + "'", short21 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
    }

    @Test
    public void test05087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05087");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("3", (int) 'c', 100, 6, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05088");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("h2300000000000", (int) '6', (short) (byte) 0, (-1), (int) (short) -1);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 0 + "'", short5 == (short) 0);
    }

    @Test
    public void test05089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05089");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray5, 52, (int) (byte) 0);
        short short23 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long28 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray5, 10, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray34 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray5, (int) '0', (int) 'b');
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
        org.junit.Assert.assertTrue("'" + short23 + "' != '" + (short) 0 + "'", short23 == (short) 0);
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + (-1L) + "'", long28 == (-1L));
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
    }

    @Test
    public void test05090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05090");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) '6', booleanArray2, (int) (short) 10, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05091");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            short short24 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, 11, (short) (byte) -16, (int) (short) 1, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + byte18 + "' != '" + (byte) 1 + "'", byte18 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '0' + "'", char19 == '0');
    }

    @Test
    public void test05092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05092");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray8, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=257");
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
    public void test05093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05093");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", 257, (byte) 1, 49, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05094");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) 52, 1, booleanArray8, 3, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
    }

    @Test
    public void test05095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05095");
        short[] shortArray11 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray11, (int) 'd', (int) (short) 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) '5', (int) '0', 10487362, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, (int) (short) 1, shortArray19, (int) '6', 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray((long) 0, 11, shortArray27, (int) ' ', (int) (byte) 0);
        int int35 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray27, (-1), (int) '4', 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long40 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray27, (int) '2', 53L, 48, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 50 out of bounds for length 5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 1L + "'", long16 == 1L);
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 48 + "'", int24 == 48);
        org.junit.Assert.assertNotNull(shortArray27);
        org.junit.Assert.assertArrayEquals(shortArray27, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray30);
        org.junit.Assert.assertArrayEquals(shortArray30, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 52 + "'", int35 == 52);
    }

    @Test
    public void test05096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05096");
        short[] shortArray8 = new short[] {};
        int int13 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray8, (int) (short) 1, (int) (byte) 0);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray16, (int) (short) 100, 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray19, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray30 = org.apache.commons.lang3.Conversion.intToShortArray(257, 1, shortArray27, 10, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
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
    }

    @Test
    public void test05097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05097");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(53, (int) (byte) 100, "h5000000000", (int) (byte) -16, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05098");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.intToBinary((int) ' ', 0, booleanArray8, 32, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'a' + "'", char10 == 'a');
    }

    @Test
    public void test05099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05099");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0(3);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'c' + "'", char1 == 'c');
    }

    @Test
    public void test05100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05100");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray8, 10, (int) (short) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long31 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, 35, 2L, 97, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
    }

    @Test
    public void test05101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05101");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29);
        int int35 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray29, (int) '4', 11, (int) (byte) 1, (int) (short) -1);
        byte byte40 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray29, (int) (byte) 0, (byte) 100, (int) (short) -1, (int) (byte) 0);
        char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray29);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray44 = org.apache.commons.lang3.Conversion.intToBinary((int) 'd', 52, booleanArray29, (int) '8', 52);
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
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 11 + "'", int35 == 11);
        org.junit.Assert.assertTrue("'" + byte40 + "' != '" + (byte) 100 + "'", byte40 == (byte) 100);
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '4' + "'", char41 == '4');
    }

    @Test
    public void test05102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05102");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 6, booleanArray10, (int) 'd', (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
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
    }

    @Test
    public void test05103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05103");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray29, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 0, 97, byteArray29, 97, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int42 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray37, (int) (byte) 10, 11, (int) (byte) 100, 100);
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
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 100L + "'", long34 == 100L);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05104");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) '4', (int) '#', intArray5, (int) (short) -1, (int) (short) 0);
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 4, (long) (-1), 8, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 5, 0L, 97, (int) (short) 10);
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
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + (-1L) + "'", long16 == (-1L));
    }

    @Test
    public void test05105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05105");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.longToShortArray(10487362L, (int) (short) 0, shortArray4, 13, 0);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray(6, 100, shortArray4, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray15, (int) 'a', (long) (short) 10, (int) '6', 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] {});
    }

    @Test
    public void test05106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05106");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray9, 11, (byte) 10, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, 97, booleanArray9, (int) '8', 0);
        java.lang.Class<?> wildcardClass23 = booleanArray9.getClass();
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + byte14 + "' != '" + (byte) 10 + "'", byte14 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '4' + "'", char17 == '4');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(wildcardClass23);
    }

    @Test
    public void test05107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05107");
        int[] intArray9 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        long long19 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) '0', (long) 100, (int) '0', 0);
        long long24 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, 52, 97L, (int) 'd', (-1));
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, (int) 'b', intArray9, (int) (short) -1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray30 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 11, intArray27, 10487362, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 0L + "'", long14 == 0L);
        org.junit.Assert.assertTrue("'" + long19 + "' != '" + 100L + "'", long19 == 100L);
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 97L + "'", long24 == 97L);
        org.junit.Assert.assertNotNull(intArray27);
        org.junit.Assert.assertArrayEquals(intArray27, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test05108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05108");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray10, (int) (short) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 0, (long) (short) -1, (int) (short) 1, 97);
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
    }

    @Test
    public void test05109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05109");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 0, byteArray20, 13, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) (short) -1, byteArray23, (int) (byte) 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05110");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(1L, (int) '4', "h230000000000f", 2, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05111");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 100 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '6' + "'", char14 == '6');
    }

    @Test
    public void test05112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05112");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("23000000000", 8, (short) (byte) 0, (int) (byte) 1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 0 + "'", short5 == (short) 0);
    }

    @Test
    public void test05113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05113");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) 'b', 0L, 0, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) (byte) 1, byteArray7, 2, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID22 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray20, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 100L + "'", long12 == 100L);
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 0L + "'", long17 == 0L);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
    }

    @Test
    public void test05114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05114");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) ' ', 12, booleanArray8, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray28, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=56");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '0' + "'", char25 == '0');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05115");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", 49, (byte) 0, (int) (short) 257, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05116");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", (int) '5', 8, 49, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05117");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray14, (int) (short) 100, 0);
        int int22 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray17, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray17, 1, (int) (byte) 0);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray17, (int) (short) 0, (int) '4', 10487362, 1);
        // The following exception was thrown during execution in test generation
        try {
            long long35 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray17, (int) (short) -1, (long) (short) 0, 0, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 97 + "'", int22 == 97);
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] {});
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 52 + "'", int30 == 52);
    }

    @Test
    public void test05118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05118");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(52, (int) '0', "", 13, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05119");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("", 32, (int) '4', (-1), (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test05120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05120");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('a');
        // The following exception was thrown during execution in test generation
        try {
            int int6 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray1, (int) (short) 1, (int) (short) 10, 8, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
    }

    @Test
    public void test05121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05121");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=50");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '2' + "'", char14 == '2');
    }

    @Test
    public void test05122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05122");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(2L, (int) (short) 10, "h500000000000", 32, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05123");
        int[] intArray9 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray9, 11, (int) (byte) 0);
        int[] intArray20 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, (int) '2', intArray9, (int) (byte) -1, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray20, 53, (long) 49, (int) (byte) -1, 35);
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
    public void test05124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05124");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("00000000000", (int) 'd', (long) (byte) 100, 53, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05125");
        java.util.UUID uUID0 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray21, (int) 'a', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray27, 13, (int) (short) -1);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'a', (int) (byte) 10, byteArray30, 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray33, 53, (int) (byte) 1);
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
    public void test05126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05126");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray8, 10, (int) (short) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=10");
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
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
    }

    @Test
    public void test05127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05127");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, 8, "h500000000000", (int) 'a', 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05128");
        int[] intArray9 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray9, 11, (int) (byte) 0);
        int[] intArray20 = org.apache.commons.lang3.Conversion.longToIntArray((long) '8', (int) 'b', intArray17, (int) 'b', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray17, 12, (long) 100, 32, (int) (byte) 100);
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
    public void test05129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05129");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary(35, 0, booleanArray10, (int) (byte) 10, 257);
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '8' + "'", char27 == '8');
    }

    @Test
    public void test05130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05130");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('2');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 10, 100, booleanArray3, 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long11 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) '8', (long) '5', 32, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 56 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, false, true, false });
    }

    @Test
    public void test05131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05131");
        java.util.UUID uUID2 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray9, 0, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray9, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray9, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, 48, byteArray9, (int) '4', 50);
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
    public void test05132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05132");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) (short) 100, byteArray26, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int37 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray26, 11, (int) (byte) -16, 97, (int) '1');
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
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05133");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray12, 48, 0);
        short[] shortArray26 = org.apache.commons.lang3.Conversion.longToShortArray(98L, (int) (short) 0, shortArray23, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long31 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray23, 0, 100L, (int) '2', 10);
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
    public void test05134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05134");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 52, (long) 10487362, (int) (short) -1, (int) (short) -1);
        char char7 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            short short14 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, (int) 'a', (short) -1, (int) (short) 257, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10487362L + "'", long6 == 10487362L);
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'b' + "'", char7 == 'b');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'b' + "'", char9 == 'b');
    }

    @Test
    public void test05135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05135");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) -1, (int) (byte) -1, "00000000000", 3, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05136");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary((int) 'd', 11, booleanArray8, (int) (byte) 1, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
    }

    @Test
    public void test05137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05137");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) '4', (-1), booleanArray12, (int) (short) 1, 0);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray31);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray31);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.longToBinary(17L, (int) (short) -1, booleanArray31, (int) 'd', 50);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '4' + "'", char32 == '4');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '4' + "'", char33 == '4');
    }

    @Test
    public void test05138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05138");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.intToBinary((int) 'b', (int) 'b', booleanArray8, 52, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
    }

    @Test
    public void test05139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05139");
        java.util.UUID uUID0 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray9, 0, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray17, (int) '2', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray17, (int) 'b', 0);
        long long28 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray23, (int) (byte) 0, (long) 1, (int) '2', (int) (short) -1);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray23, (int) 'b', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID33 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray31, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 1L + "'", long28 == 1L);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05140");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray10, (int) 'b', (int) (byte) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary(10L, 97, booleanArray10, 97, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '4' + "'", char24 == '4');
    }

    @Test
    public void test05141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05141");
        java.util.UUID uUID2 = null;
        byte[] byteArray7 = new byte[] {};
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray7, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray10, (-1), (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray13, 98, (long) '2', 0, (int) (short) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray13, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray(98, 50, byteArray21, 2, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
    }

    @Test
    public void test05142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05142");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 97 is not within array length 6");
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
    }

    @Test
    public void test05143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05143");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) 100, (int) (byte) 1, "h230000000000f", 257, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h230000000000f" + "'", str5, "h230000000000f");
    }

    @Test
    public void test05144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05144");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        byte byte27 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) (byte) 100, (byte) 10, (int) (short) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 13 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte27 + "' != '" + (byte) 10 + "'", byte27 == (byte) 10);
    }

    @Test
    public void test05145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05145");
        int[] intArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray0, 99, 11L, (int) 'a', 8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05146");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        long long19 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, (int) (short) 10, 0L, 52, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) 8, 8, byteArray6, (int) (byte) -16, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long19 + "' != '" + 0L + "'", long19 == 0L);
    }

    @Test
    public void test05147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05147");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h2300000000000", (int) (byte) 0, (int) 'c', (int) '#', 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05148");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray7, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) '6', (-1L), 4, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
    }

    @Test
    public void test05149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05149");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray10, 5, (int) (short) 1);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (byte) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.intToBinary(8, (int) '5', booleanArray10, (int) (byte) 0, (int) '6');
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
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '1' + "'", char29 == '1');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '4' + "'", char32 == '4');
    }

    @Test
    public void test05150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05150");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray7, (-1), (int) (short) 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray7, 1, (int) (byte) 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 10, booleanArray14, (int) '5', 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '2' + "'", char8 == '2');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '2' + "'", char15 == '2');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '2' + "'", char16 == '2');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '4' + "'", char17 == '4');
    }

    @Test
    public void test05151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05151");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("3", 8, (byte) 100, 11, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05152");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray14, 4, (int) (byte) -1);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray(100, (int) '#', shortArray22, (int) '8', (-1));
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray22, 2, (int) (short) 257, (-1), (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int35 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray22, 48, 6, 5, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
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
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] {});
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 257 + "'", int30 == 257);
    }

    @Test
    public void test05153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05153");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 35 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
    }

    @Test
    public void test05154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05154");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('4');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 0, booleanArray3, 13, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, true, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
    }

    @Test
    public void test05155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05155");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '0' + "'", char19 == '0');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
    }

    @Test
    public void test05156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05156");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('4');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, (int) (byte) 0);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.longToBinary(0L, 11, booleanArray3, 98, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 98 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '4' + "'", char6 == '4');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + '2' + "'", char7 == '2');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
    }

    @Test
    public void test05157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05157");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray0, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05158");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, (int) (byte) 1, "h500000000000", 10487362, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05159");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray10, 0, (int) (short) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray30);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray30, 4);
        // The following exception was thrown during execution in test generation
        try {
            char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray30, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
    }

    @Test
    public void test05160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05160");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID5 = null;
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID5, byteArray8, (int) '1', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '1', byteArray8, 52, (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray(48, 52, byteArray24, (int) '5', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray24, (int) (byte) 0, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05161");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray12, (int) 'b', (int) (byte) 0);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, (int) '6', booleanArray12, 0, (int) (byte) 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.intToBinary(1, (int) (short) -1, booleanArray12, 100, (int) (byte) 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            long long33 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) (short) -1, (long) '2', 32, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
    }

    @Test
    public void test05162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05162");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        long long26 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, 52, 54307L, (int) '8', 0);
        // The following exception was thrown during execution in test generation
        try {
            char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 50 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 54307L + "'", long26 == 54307L);
    }

    @Test
    public void test05163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05163");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (short) 0, 10, "h500000000000", (int) (byte) 0, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h500000000000" + "'", str5, "h500000000000");
    }

    @Test
    public void test05164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05164");
        java.util.UUID uUID0 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray11, 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray19, (int) '2', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray19, (int) 'a', (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray25, 13, (int) (short) -1);
        long long33 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray28, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray28, 53, 257);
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
        org.junit.Assert.assertTrue("'" + long33 + "' != '" + 100L + "'", long33 == 100L);
    }

    @Test
    public void test05165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05165");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray31, (-1), (int) (byte) 0);
        long long39 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray31, (int) '5', (long) 5, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.longToBinary(32L, (int) (short) 257, booleanArray31, 0, 10487362);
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
        org.junit.Assert.assertTrue("'" + long39 + "' != '" + 5L + "'", long39 == 5L);
    }

    @Test
    public void test05166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05166");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, (int) (short) 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray12, (int) '1', 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        int int36 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, 1, (int) (byte) 100, (int) (short) 10, (int) (byte) 0);
        boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.intToBinary(97, (int) (byte) -1, booleanArray12, 1, (int) (short) 0);
        boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 1, booleanArray39, 2, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long47 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray39, 3, 0L, 13, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 100 + "'", int36 == 100);
        org.junit.Assert.assertNotNull(booleanArray39);
        assertBooleanArrayEquals(booleanArray39, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05167");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 2);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '1' + "'", char9 == '1');
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + '4' + "'", char11 == '4');
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '4' + "'", char12 == '4');
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '4' + "'", char13 == '4');
    }

    @Test
    public void test05168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05168");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) '0', (long) 'a', (int) (byte) 100, (int) (byte) 0);
        long long27 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, 1, (long) 'a', 1, (int) (short) 0);
        short short32 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, (int) '1', (short) (byte) 100, 50, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char34 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 54 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '4' + "'", char17 == '4');
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 97L + "'", long22 == 97L);
        org.junit.Assert.assertTrue("'" + long27 + "' != '" + 97L + "'", long27 == 97L);
        org.junit.Assert.assertTrue("'" + short32 + "' != '" + (short) 100 + "'", short32 == (short) 100);
    }

    @Test
    public void test05169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05169");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray12, 0, (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.shortToBinary((short) 100, (int) (byte) 0, booleanArray12, 5, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
    }

    @Test
    public void test05170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05170");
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
        // The following exception was thrown during execution in test generation
        try {
            long long42 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, 100, 100L, 10487362, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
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
    }

    @Test
    public void test05171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05171");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        int int28 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) ' ', (int) (short) 257, shortArray12, 97, 0);
        long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 6, 0L, 10487362, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (short) -1, 5L, 98, (int) 'd');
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
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 0L + "'", long36 == 0L);
    }

    @Test
    public void test05172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05172");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        byte[] byteArray8 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray5, (int) (short) -1, (int) (byte) 0);
        long long13 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) 'd', byteArray8, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray16, 53, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 100L + "'", long13 == 100L);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
    }

    @Test
    public void test05173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05173");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray7, (-1), (int) (byte) 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray10, 98, (long) '2', 0, (int) (short) -1);
        long long20 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray10, 13, 56L, 98, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) '1', 257, 49, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 50L + "'", long15 == 50L);
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 56L + "'", long20 == 56L);
    }

    @Test
    public void test05174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05174");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        // The following exception was thrown during execution in test generation
        try {
            char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
    }

    @Test
    public void test05175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05175");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29);
        // The following exception was thrown during execution in test generation
        try {
            long long38 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray29, 0, (-1L), (int) '5', 53);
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
    }

    @Test
    public void test05176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05176");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(1, 52, "0", 97, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05177");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray29, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', 10487362, byteArray29, (int) '4', 8);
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
    public void test05178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05178");
        short[] shortArray11 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray11, (int) 'd', (int) (short) 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) '5', (int) '0', 10487362, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, (int) (short) 1, shortArray19, (int) '6', 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray((long) 0, 11, shortArray27, (int) ' ', (int) (byte) 0);
        long long35 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray27, 52, 54307L, (int) '4', (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long40 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray27, 10, 0L, 2, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 1L + "'", long16 == 1L);
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 48 + "'", int24 == 48);
        org.junit.Assert.assertNotNull(shortArray27);
        org.junit.Assert.assertArrayEquals(shortArray27, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray30);
        org.junit.Assert.assertArrayEquals(shortArray30, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long35 + "' != '" + 54307L + "'", long35 == 54307L);
    }

    @Test
    public void test05179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05179");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", 50, 1553L, (int) '0', 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05180");
        byte[] byteArray16 = new byte[] { (byte) 10, (byte) 0 };
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray16, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray16, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray24, (int) '2', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray24, (int) 'a', (int) (byte) 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray30, 13, (int) (short) -1);
        int int38 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray30, 0, (int) ' ', 97, 0);
        byte[] byteArray41 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray30, 97, (-1));
        byte[] byteArray44 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray41, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray47 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', (int) (short) 1, byteArray41, 100, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long52 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray41, (int) '1', (long) 10487362, 0, 53);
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
    }

    @Test
    public void test05181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05181");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
        char char38 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short43 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray32, (int) (short) 100, (short) (byte) -16, 1, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '4' + "'", char34 == '4');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '2' + "'", char36 == '2');
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '0' + "'", char38 == '0');
    }

    @Test
    public void test05182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05182");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray0, 35, (short) (byte) -1, (int) (short) 0, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05183");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, (int) '1', "h500000000000", 0, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05184");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 10 };
        long long9 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.longToShortArray(53L, (int) (byte) 10, shortArray4, 100, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 6, 49, 4, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 1L + "'", long9 == 1L);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) -1, (short) 10 });
    }

    @Test
    public void test05185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05185");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray10, 0, (int) (short) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            long long36 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, 8, 9223372034707619872L, (int) (short) 10, 49);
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
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
    }

    @Test
    public void test05186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05186");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray17, (int) '1', (int) (byte) -1);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray20, (int) (short) 1, (-1));
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray20, (int) (byte) 1, (int) (short) -1);
        long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray31, 100, (long) 49, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int41 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray31, 99, (int) '8', 32, (int) '1');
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
    public void test05187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05187");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(3, (int) '6', "3", (int) (short) 1, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05188");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) ' ', 12, booleanArray8, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -13 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '0' + "'", char25 == '0');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05189");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000000000000", (int) '1', 48, 13, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 49 out of bounds for length 20");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05190");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", 99, (byte) -16, 98, 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) -16 + "'", byte5 == (byte) -16);
    }

    @Test
    public void test05191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05191");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -16, (int) '6', "00000000000", 3, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05192");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("hi!", 98, 11L, 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 98 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05193");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray9, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) 'd', byteArray9, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) '#', (int) 'c', byteArray9, 0, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 100L + "'", long14 == 100L);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
    }

    @Test
    public void test05194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05194");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 1, 2, booleanArray10, 3, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, (int) '5');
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
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '0' + "'", char26 == '0');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '2' + "'", char32 == '2');
        org.junit.Assert.assertNotNull(booleanArray35);
        assertBooleanArrayEquals(booleanArray35, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05195");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray0, 98, 49, (int) '5', 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05196");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, (int) (short) 257, (long) (byte) -16, (int) '6', 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 1L + "'", long16 == 1L);
    }

    @Test
    public void test05197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05197");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("0", (int) '#', 53L, 8, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 35 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05198");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray((int) '6', (int) '5', byteArray17, 0, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
    public void test05199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05199");
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray9);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray9, (-1), (int) (short) 0);
        boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray9, 1, (int) (byte) 0);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (byte) 10, booleanArray9, (int) (short) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.longToBinary(4L, 11, booleanArray19, 48, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '2' + "'", char10 == '2');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray16);
        assertBooleanArrayEquals(booleanArray16, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { false, true, false, false });
    }

    @Test
    public void test05200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05200");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 100, 13, booleanArray3, 3, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'd' + "'", char5 == 'd');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
    }

    @Test
    public void test05201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05201");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray18, (int) 'b', 0);
        short short29 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray18, (int) (byte) 1, (short) (byte) 100, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((-16L), (int) (byte) 100, byteArray18, 4, 100);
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
        org.junit.Assert.assertTrue("'" + short29 + "' != '" + (short) 100 + "'", short29 == (short) 100);
    }

    @Test
    public void test05202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05202");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] {};
        byte[] byteArray6 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray3, (int) (short) -1, (int) (byte) 0);
        long long11 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, 0, (long) (byte) -1, 0, (int) '0');
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 0, 11, 11, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray6, 52, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + (-1L) + "'", long11 == (-1L));
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 11 + "'", int16 == 11);
    }

    @Test
    public void test05203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05203");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 10 };
        long long9 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', (int) '8', shortArray4, (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long17 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, 10487362, (long) (byte) 100, 5, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
    public void test05204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05204");
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = org.apache.commons.lang3.Conversion.intToByteArray((int) '#', (int) '4', byteArray2, 98, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05205");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray19, (int) '1', (int) (byte) -1);
        int int27 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray22, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray22, (int) (short) 1, (-1));
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray22, (int) (byte) 1, (int) (short) -1);
        long long38 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray33, 100, (long) 49, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.longToShortArray(6L, 100, shortArray33, 48, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 49L + "'", long38 == 49L);
    }

    @Test
    public void test05206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05206");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 0, booleanArray8, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 98 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05207");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray5, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, 1L, 53, (int) '2');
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
    public void test05208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05208");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) (short) 100, byteArray28, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, (int) 'd', byteArray28, 4, (int) (byte) 10);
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
    public void test05209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05209");
        byte[] byteArray10 = new byte[] {};
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray10, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray10, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray10, 52, (int) (byte) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray23, 0, (int) (short) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray(100, 50, byteArray26, (int) 'a', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) 99, 49, byteArray26, (int) (byte) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.intToByteArray(50, 13, byteArray26, (int) 'c', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) -1 + "'", short15 == (short) -1);
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) 0 + "'", short20 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
    }

    @Test
    public void test05210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05210");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 0);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            long long36 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, 12, 2L, (int) (byte) 1, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '1' + "'", char27 == '1');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '4' + "'", char30 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '1' + "'", char31 == '1');
    }

    @Test
    public void test05211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05211");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 10, (short) (byte) -1, (int) ' ', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05212");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('1');
        long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 32, (long) 35, 32, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 100 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, false, false });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
    }

    @Test
    public void test05213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05213");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID7 = null;
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID7, byteArray10, (int) '1', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray10, (int) '2', 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray10, 0, 2);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.intToByteArray((int) '4', (-1), byteArray10, (int) '1', (int) (byte) -1);
        int int37 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray32, (int) (byte) -1, (int) 'a', (int) '0', 0);
        int int42 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray32, 0, 53, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray45 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray32, (int) (byte) 0, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 97 + "'", int37 == 97);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 53 + "'", int42 == 53);
    }

    @Test
    public void test05214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05214");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) 1, 1, "h2300000000000", 4, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05215");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h500000000000", (int) (short) -1, (short) 10, 0, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05216");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        byte[] byteArray8 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray5, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray11 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray8, (-1), (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray11, 98, (long) '2', 0, (int) (short) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray11, 0, (int) (short) 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray19, (int) (short) 10, (short) (byte) 10, (int) (short) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID26 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray19, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 50L + "'", long16 == 50L);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertTrue("'" + short24 + "' != '" + (short) 10 + "'", short24 == (short) 10);
    }

    @Test
    public void test05217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05217");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 10, 49, "23000000000", 5, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05218");
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = org.apache.commons.lang3.Conversion.longToByteArray((-16L), (int) (byte) 10, byteArray2, 35, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05219");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("00000000000", (-1), (short) (byte) -1, 3, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05220");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 100, booleanArray13, (int) (short) 1, 0);
        int int21 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray13, 1, 50, (int) ' ', (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        // The following exception was thrown during execution in test generation
        try {
            char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 12 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 50 + "'", int21 == 50);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + 'b' + "'", char22 == 'b');
    }

    @Test
    public void test05221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05221");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray10, (int) (short) 1, (int) (short) -1);
        int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        int int31 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 50, (int) '#', 53, (int) (short) -1);
        java.lang.Class<?> wildcardClass32 = shortArray10.getClass();
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 10L + "'", long18 == 10L);
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 1 + "'", int26 == 1);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 35 + "'", int31 == 35);
        org.junit.Assert.assertNotNull(wildcardClass32);
    }

    @Test
    public void test05222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05222");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(10, (int) (byte) -16, "h5000000000", 98, (int) (short) 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h5000000000" + "'", str5, "h5000000000");
    }

    @Test
    public void test05223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05223");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.longToBinary((long) 5, (int) '6', booleanArray7, 0, (int) (short) 1);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) '2', booleanArray7, 11, 0);
        boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.longToBinary((long) '#', 4, booleanArray18, (int) (short) -1, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray18, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'd' + "'", char8 == 'd');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'b' + "'", char9 == 'b');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'd' + "'", char10 == 'd');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { false, true, false, true });
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '5' + "'", char14 == '5');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'a' + "'", char15 == 'a');
        org.junit.Assert.assertNotNull(booleanArray18);
        assertBooleanArrayEquals(booleanArray18, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray21);
        assertBooleanArrayEquals(booleanArray21, new boolean[] { false, true, false, true });
    }

    @Test
    public void test05224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05224");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray(49L, (int) 'a', intArray11, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray(1553L, (int) '8', intArray11, (int) '#', 4);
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
    public void test05225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05225");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 0);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char32 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int37 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) (short) 1, 0, 100, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '1' + "'", char27 == '1');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '4' + "'", char30 == '4');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '1' + "'", char32 == '1');
    }

    @Test
    public void test05226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05226");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("", (int) (short) 257, (short) (byte) 0, 49, 0);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 0 + "'", short5 == (short) 0);
    }

    @Test
    public void test05227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05227");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, 12, "h0000000000", 11, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05228");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray((int) ' ', (int) (short) 257, shortArray14, 97, 0);
        long long38 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, 6, 0L, 10487362, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.longToShortArray(17L, (int) (short) 257, shortArray14, (int) (byte) 100, (int) 'c');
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
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 0L + "'", long38 == 0L);
    }

    @Test
    public void test05229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05229");
        short[] shortArray10 = new short[] {};
        int int15 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray10, (int) (short) 1, (int) (byte) 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray18, (int) (short) 100, 0);
        int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray21, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray29 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray21, 1, (int) (byte) 0);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray29, (int) '0', (int) (short) -1);
        short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray(97, 53, shortArray32, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long40 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray32, (int) '4', 35L, 0, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] {});
    }

    @Test
    public void test05230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05230");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('8');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) (byte) -1, booleanArray3, 12, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 12 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, false, false });
    }

    @Test
    public void test05231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05231");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 1, 32, shortArray15, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) 100, 50, shortArray18, 5, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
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
    public void test05232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05232");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 0, (int) 'b', 4, 2);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) 0, 35, shortArray12, 50, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.longToShortArray(54307L, 13, shortArray12, 52, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 10487362 + "'", int20 == 10487362);
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test05233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05233");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("3", (int) (byte) 10, 10487362L, 8, 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10487362L + "'", long5 == 10487362L);
    }

    @Test
    public void test05234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05234");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) '4', byteArray7, 35, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short31 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray26, (int) (byte) 10, (short) (byte) -1, 53, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05235");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("3", (int) 'a', (byte) 0, (int) '#', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05236");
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
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray30);
        char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray30, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray30, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=100");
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
        org.junit.Assert.assertTrue("'" + byte36 + "' != '" + (byte) 0 + "'", byte36 == (byte) 0);
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '1' + "'", char39 == '1');
    }

    @Test
    public void test05237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05237");
        int[] intArray13 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray13, 11, (int) (byte) 0);
        int[] intArray24 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray13, 100, 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', 52, intArray13, 10487362, 0);
        long long32 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 0, (long) '1', 4, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) '2', (-1), intArray13, 32, 97);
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
    }

    @Test
    public void test05238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05238");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        short short32 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray27, (int) (byte) 10, (short) (byte) -1, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long37 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray27, 35, 50L, 10487362, 35);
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
        org.junit.Assert.assertTrue("'" + short32 + "' != '" + (short) -1 + "'", short32 == (short) -1);
    }

    @Test
    public void test05239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05239");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -1, 8, "h230000000000f", 11, (int) (byte) 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h230000000000f" + "'", str5, "h230000000000f");
    }

    @Test
    public void test05240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05240");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray(100L, 8, byteArray29, 10487362, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short37 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray29, 53, (short) 1, (int) (short) 10, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test05241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05241");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] {};
        byte[] byteArray6 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray3, (int) (short) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray9 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray6, 1, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
    }

    @Test
    public void test05242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05242");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray18, (int) 'a', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 53, byteArray24, (int) (short) 1, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
    public void test05243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05243");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, 3, "", (int) (byte) 0, 1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "c" + "'", str5, "c");
    }

    @Test
    public void test05244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05244");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray5, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID23 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray5, 10487362);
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
    public void test05245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05245");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -16, (int) '4', "", (int) 'c', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05246");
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
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray30, 10487362, 12);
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
    public void test05247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05247");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray10, (int) 'b', (int) (byte) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(0, 97, booleanArray10, 52, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
    }

    @Test
    public void test05248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05248");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000000000000", 0, (-1L), (int) (byte) 1, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot convert 'h' to a hexadecimal digit");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05249");
        short[] shortArray10 = new short[] {};
        int int15 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray10, (int) (short) 1, (int) (byte) 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray18, (int) (short) 100, 0);
        int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray21, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray29 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray21, 1, (int) (byte) 0);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray29, (int) '0', (int) (short) -1);
        long long37 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray29, (int) '0', 53L, 48, (int) (byte) -1);
        short[] shortArray40 = org.apache.commons.lang3.Conversion.intToShortArray(5, (int) (short) 100, shortArray29, (int) '1', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long45 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray29, 97, (long) '5', 10487362, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 53L + "'", long37 == 53L);
        org.junit.Assert.assertNotNull(shortArray40);
        org.junit.Assert.assertArrayEquals(shortArray40, new short[] {});
    }

    @Test
    public void test05250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05250");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -16, 10, "", 0, 2);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "ff" + "'", str5, "ff");
    }

    @Test
    public void test05251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05251");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray12, 0, (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, 53, booleanArray32, (int) '2', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
    }

    @Test
    public void test05252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05252");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray4, (int) '1', 0);
        long long22 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray17, 35, (long) 32, 5, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray17, (int) 'a', 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 32L + "'", long22 == 32L);
    }

    @Test
    public void test05253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05253");
        short[] shortArray8 = new short[] {};
        int int13 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray8, (int) (short) 1, (int) (byte) 0);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray16, (int) (short) 100, 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray19, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray30 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 0, 12, shortArray27, (int) 'c', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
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
    }

    @Test
    public void test05254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05254");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("ff", (int) '5', (int) (short) 10, (int) 'a', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05255");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray26, (int) ' ', 0);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray26, 100, 49L, 53, (int) (byte) 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.intToByteArray(10487362, 10, byteArray26, 2, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long42 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray37, 1, (long) 2, 0, (int) '#');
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
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 49L + "'", long34 == 49L);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05256");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray((int) ' ', (int) (short) 257, shortArray14, 97, 0);
        long long38 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, 6, 0L, 10487362, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.longToShortArray(24L, 12, shortArray14, 13, (int) 'd');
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
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 0L + "'", long38 == 0L);
    }

    @Test
    public void test05257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05257");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray10, 5, (int) (short) 1);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (byte) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.longToBinary(4L, 10487362, booleanArray10, 35, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '4' + "'", char32 == '4');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '1' + "'", char33 == '1');
    }

    @Test
    public void test05258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05258");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            short short7 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, 12, (short) (byte) 10, 0, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '5' + "'", char2 == '5');
    }

    @Test
    public void test05259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05259");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) '4', (-1), booleanArray12, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -16, 50, booleanArray12, (int) (short) 1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05260");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray2, 0, (long) '#', (int) '0', (int) '4');
        long long22 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray2, (int) (short) 0, (long) 1, 5, (int) '2');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, 4, byteArray2, (int) '1', 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 0 + "'", short12 == (short) 0);
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 35L + "'", long17 == 35L);
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 1L + "'", long22 == 1L);
    }

    @Test
    public void test05261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05261");
        boolean[] booleanArray16 = new boolean[] { false, true, false, false, false, false };
        byte byte21 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray16, 1, (byte) 1, 5, 0);
        int int26 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray16, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray16);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray16, (int) '1', 0);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray16, 52, (int) (byte) -1);
        boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray33, (int) (short) 100, 0);
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray36);
        long long42 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray36, (int) (byte) 1, (long) '2', (int) (byte) -1, (int) (byte) 0);
        boolean[] booleanArray45 = org.apache.commons.lang3.Conversion.longToBinary((long) 97, 10, booleanArray36, 50, (-1));
        char char46 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray36);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray49 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -1, 10487362, booleanArray36, (int) (byte) 0, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray16);
        assertBooleanArrayEquals(booleanArray16, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte21 + "' != '" + (byte) 1 + "'", byte21 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 52 + "'", int26 == 52);
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray36);
        assertBooleanArrayEquals(booleanArray36, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertTrue("'" + long42 + "' != '" + 50L + "'", long42 == 50L);
        org.junit.Assert.assertNotNull(booleanArray45);
        assertBooleanArrayEquals(booleanArray45, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char46 + "' != '" + '2' + "'", char46 == '2');
    }

    @Test
    public void test05262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05262");
        java.util.UUID uUID2 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray7, 0, (int) (short) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray15, (int) (short) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, 32, byteArray15, (-1), 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
    public void test05263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05263");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -13 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
    }

    @Test
    public void test05264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05264");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(0L, 0, "h0000000000", 13, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 13 out of bounds for length 11");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05265");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(0, 0, "", (int) '5', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 53 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05266");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        byte byte34 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray29, 32, (byte) 100, 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29);
        char char37 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29, 5);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.intToBinary(3, 257, booleanArray29, 32, 100);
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
        org.junit.Assert.assertTrue("'" + byte34 + "' != '" + (byte) 100 + "'", byte34 == (byte) 100);
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '0' + "'", char37 == '0');
    }

    @Test
    public void test05267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05267");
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
            byte[] byteArray47 = org.apache.commons.lang3.Conversion.intToByteArray(10, 52, byteArray44, (int) 'c', (int) (byte) 10);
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
    public void test05268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05268");
        int[] intArray11 = new int[] { (short) 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray11, (-1), (int) (short) -1);
        long long24 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray11, (int) '8', 0);
        long long32 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) '8', (long) 50, 11, (int) (byte) -1);
        int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) 100, 0, intArray11, (int) '4', 0);
        int[] intArray38 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, 35, intArray35, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray41 = org.apache.commons.lang3.Conversion.longToIntArray(1553L, (int) (byte) 100, intArray38, (int) (byte) 10, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 10L + "'", long16 == 10L);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 100L + "'", long24 == 100L);
        org.junit.Assert.assertNotNull(intArray27);
        org.junit.Assert.assertArrayEquals(intArray27, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 50L + "'", long32 == 50L);
        org.junit.Assert.assertNotNull(intArray35);
        org.junit.Assert.assertArrayEquals(intArray35, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray38);
        org.junit.Assert.assertArrayEquals(intArray38, new int[] { 100 });
    }

    @Test
    public void test05269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05269");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray13, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray13, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 100, 8, booleanArray13, 5, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 5 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'd' + "'", char15 == 'd');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'd' + "'", char17 == 'd');
    }

    @Test
    public void test05270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05270");
        int[] intArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray0, 0, (-536788991L), 49, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05271");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 1, 2, "ff", (-1), (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05272");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) -16, 32, "", 32, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05273");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, 10487362, (int) (short) -1, (int) 'd', 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05274");
        short[] shortArray10 = new short[] {};
        int int15 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray10, (int) (short) 1, (int) (byte) 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray18, (int) (short) 100, 0);
        int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray21, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray29 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray21, 1, (int) (byte) 0);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray29, (int) '0', (int) (short) -1);
        short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray(97, 53, shortArray32, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int40 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray35, 10487362, (int) (byte) 1, (int) '2', (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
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
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] {});
    }

    @Test
    public void test05275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05275");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 8, byteArray8, 50, (int) (byte) -1);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray((long) 100, 10, byteArray8, 100, (int) (byte) 0);
        short short32 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, 257, (short) -1, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) (byte) -1, byteArray8, (int) 'b', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 98 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertTrue("'" + short32 + "' != '" + (short) -1 + "'", short32 == (short) -1);
    }

    @Test
    public void test05276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05276");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0(12);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '3' + "'", char1 == '3');
    }

    @Test
    public void test05277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05277");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray8, 10, (int) (short) -1);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test05278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05278");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 1, (int) (byte) 100, "23000000000", 5, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05279");
        int[] intArray13 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray13, 11, (int) (byte) 0);
        int[] intArray24 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray13, 100, 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, 50, intArray24, (int) (byte) -1, (int) (byte) -1);
        long long32 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray24, (int) (short) 0, 0L, (int) '0', (-1));
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 1, 97, intArray24, 0, 35);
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
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 0L + "'", long32 == 0L);
    }

    @Test
    public void test05280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05280");
        int[] intArray11 = new int[] { (short) 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray11, (-1), (int) (short) -1);
        long long24 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray11, (int) '8', 0);
        long long32 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) '8', (long) 50, 11, (int) (byte) -1);
        int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) 100, 0, intArray11, (int) '4', 0);
        int[] intArray38 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, 35, intArray35, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray41 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, (int) (byte) -16, intArray35, 257, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 10L + "'", long16 == 10L);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 100L + "'", long24 == 100L);
        org.junit.Assert.assertNotNull(intArray27);
        org.junit.Assert.assertArrayEquals(intArray27, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 50L + "'", long32 == 50L);
        org.junit.Assert.assertNotNull(intArray35);
        org.junit.Assert.assertArrayEquals(intArray35, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray38);
        org.junit.Assert.assertArrayEquals(intArray38, new int[] { 100 });
    }

    @Test
    public void test05281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05281");
        java.util.UUID uUID2 = null;
        byte[] byteArray7 = new byte[] {};
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray7, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray10, (-1), (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray13, 98, (long) '2', 0, (int) (short) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray13, 0, (int) (short) 0);
        short short26 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray21, 0, (short) -1, 12, (int) (short) 100);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray29 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) (short) 0, byteArray21, 1, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
        org.junit.Assert.assertTrue("'" + short26 + "' != '" + (short) -1 + "'", short26 == (short) -1);
    }

    @Test
    public void test05282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05282");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID3 = null;
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, 0, 2, (int) ' ', 52);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID3, byteArray4, 4, 0);
        short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 0, (short) 1, (int) 'a', (int) 'b');
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray(100, 48, byteArray4, (int) '2', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray28 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray25, 49, (int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) -1 + "'", short9 == (short) -1);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 2 + "'", int14 == 2);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertTrue("'" + short22 + "' != '" + (short) 1 + "'", short22 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
    }

    @Test
    public void test05283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05283");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) '1', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '1', byteArray9, 52, (int) (byte) 0);
        short short30 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray25, 100, (short) 0, (int) (short) -1, 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, (int) (short) 0, byteArray25, 4, 0);
        long long38 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray25, (int) (byte) 10, 32L, (int) (byte) 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray41 = org.apache.commons.lang3.Conversion.intToByteArray(48, (int) (short) 10, byteArray25, (int) (byte) 10, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
        org.junit.Assert.assertTrue("'" + short30 + "' != '" + (short) 0 + "'", short30 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 32L + "'", long38 == 32L);
    }

    @Test
    public void test05284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05284");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'a', (int) (byte) 10, byteArray29, 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int37 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray29, 50, (int) '5', 10, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 50 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test05285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05285");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, 0, 2, (int) ' ', 52);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 98, byteArray2, (int) '0', 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 2 + "'", int12 == 2);
    }

    @Test
    public void test05286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05286");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 5);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray10, 98, (int) (byte) 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray25);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary(54L, 11, booleanArray25, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short34 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray25, 12, (short) 1, (int) ' ', 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05287");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray17, 0, 1553L, 10, 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, (int) 'b', byteArray17, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int30 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray17, (int) (byte) 100, (int) '8', (int) (short) 0, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) -1 + "'", short9 == (short) -1);
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 0 + "'", short14 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 1553L + "'", long22 == 1553L);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
    }

    @Test
    public void test05288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05288");
        byte[] byteArray2 = new byte[] { (byte) 10, (byte) 0 };
        int int7 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, 12, (short) 1, 3, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test05289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05289");
        boolean[] booleanArray10 = new boolean[] { true, false, true, true };
        char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray10, 8, (int) (byte) 0);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 100, booleanArray15, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.intToBinary(35, (int) (short) 257, booleanArray18, (int) '1', (int) '#');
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
    }

    @Test
    public void test05290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05290");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 98, 13, (int) (short) 100, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '2' + "'", char18 == '2');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '0' + "'", char19 == '0');
    }

    @Test
    public void test05291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05291");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32, 2);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
        // The following exception was thrown during execution in test generation
        try {
            char char38 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 50 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '2' + "'", char36 == '2');
    }

    @Test
    public void test05292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05292");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray14, (int) (short) 100, 0);
        int int22 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray17, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray17, 1, (int) (byte) 0);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray17, (int) (short) 0, (int) '4', 10487362, 1);
        // The following exception was thrown during execution in test generation
        try {
            int int35 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray17, (int) '2', (int) '2', 35, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 97 + "'", int22 == 97);
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] {});
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 52 + "'", int30 == 52);
    }

    @Test
    public void test05293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05293");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 53 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '2' + "'", char18 == '2');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
    }

    @Test
    public void test05294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05294");
        short[] shortArray11 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray11, (int) 'd', (int) (short) 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) '5', (int) '0', 10487362, 0);
        int int29 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) (byte) -1, 10487362, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.intToShortArray(8, 32, shortArray19, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray(13, (int) ' ', shortArray32, (int) '6', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 1L + "'", long16 == 1L);
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 48 + "'", int24 == 48);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 10487362 + "'", int29 == 10487362);
        org.junit.Assert.assertNotNull(shortArray32);
        org.junit.Assert.assertArrayEquals(shortArray32, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
    }

    @Test
    public void test05295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05295");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(10487362L, 3, "00000000000", 0, 10);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "8c004100000" + "'", str5, "8c004100000");
    }

    @Test
    public void test05296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05296");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 10 };
        long long9 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) '5', (long) (byte) 0, (int) '8', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray17 = org.apache.commons.lang3.Conversion.longToShortArray((long) '3', 100, shortArray4, 48, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 1L + "'", long9 == 1L);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 0L + "'", long14 == 0L);
    }

    @Test
    public void test05297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05297");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray12, 0, (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32, 4);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.longToBinary(52L, (int) '3', booleanArray32, 0, (int) '8');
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '8' + "'", char29 == '8');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '4' + "'", char33 == '4');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
    }

    @Test
    public void test05298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05298");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(11L, (int) '2', "00000000000", 48, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "00000000000" + "'", str5, "00000000000");
    }

    @Test
    public void test05299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05299");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, (int) (short) 1, "", (int) (byte) 1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05300");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray(49L, (int) 'a', intArray11, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) 99, (int) 'a', intArray22, 1, 5);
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
    public void test05301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05301");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] {};
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray7, 52, (int) (byte) 0);
        short short25 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long30 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray7, 10, (int) (short) 0);
        byte[] byteArray36 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 5, byteArray33, (int) (short) 0, (int) (byte) 0);
        short short41 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray33, 100, (short) 1, 8, 0);
        int int46 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray33, 10487362, (int) '4', 50, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray49 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray33, 35, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) -1 + "'", short12 == (short) -1);
        org.junit.Assert.assertTrue("'" + short17 + "' != '" + (short) 0 + "'", short17 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertTrue("'" + short25 + "' != '" + (short) 0 + "'", short25 == (short) 0);
        org.junit.Assert.assertTrue("'" + long30 + "' != '" + (-1L) + "'", long30 == (-1L));
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertTrue("'" + short41 + "' != '" + (short) 1 + "'", short41 == (short) 1);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 52 + "'", int46 == 52);
    }

    @Test
    public void test05302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05302");
        int[] intArray7 = new int[] { (short) 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray7, (int) (byte) 0, (int) (byte) -1);
        int[] intArray18 = org.apache.commons.lang3.Conversion.longToIntArray(0L, 0, intArray15, (int) '4', (int) (short) -1);
        long long23 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, 97, (long) 97, (int) 'b', (int) (byte) -1);
        long long28 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, (int) '6', 6L, (int) (short) -1, 0);
        int[] intArray31 = org.apache.commons.lang3.Conversion.longToIntArray(5L, (int) (byte) 1, intArray15, (int) (byte) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long36 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, (int) 'a', 0L, 1, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10L + "'", long12 == 10L);
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray18);
        org.junit.Assert.assertArrayEquals(intArray18, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long23 + "' != '" + 97L + "'", long23 == 97L);
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 6L + "'", long28 == 6L);
        org.junit.Assert.assertNotNull(intArray31);
        org.junit.Assert.assertArrayEquals(intArray31, new int[] { 100 });
    }

    @Test
    public void test05303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05303");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray22);
        // The following exception was thrown during execution in test generation
        try {
            long long28 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray22, 97, (long) 52, 4, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 6");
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
    }

    @Test
    public void test05304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05304");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 52, (long) 10487362, (int) (short) -1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short11 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, (int) '3', (short) -1, 52, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10487362L + "'", long6 == 10487362L);
    }

    @Test
    public void test05305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05305");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, (int) '2', "23000000000", 10487362, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05306");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", (int) (byte) 10, 0, (int) '6', (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05307");
        java.util.UUID uUID0 = null;
        byte[] byteArray19 = new byte[] { (byte) 10, (byte) 0 };
        int int24 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray19, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray19, 0, (int) (short) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray27, (int) '2', 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray27, (int) 'a', (int) (byte) 0);
        byte[] byteArray36 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray33, 13, (int) (short) -1);
        int int41 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray33, 0, (int) ' ', 97, 0);
        byte[] byteArray44 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray33, 97, (-1));
        byte[] byteArray47 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray44, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray50 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', (int) (short) 1, byteArray44, 100, (int) (byte) 0);
        byte[] byteArray53 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '#', byteArray50, 100, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray56 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray50, 53, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 32 + "'", int41 == 32);
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05308");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 1, 32, shortArray13, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int21 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray13, 13, 100, (int) (byte) 0, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test05309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05309");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, (int) 'b', booleanArray2, (int) '0', (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05310");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 0, (int) (short) 257, "h5000000000000000000", 10487362, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05311");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("00000000000", 8, (byte) 100, (int) (byte) -1, (int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05312");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('d');
        // The following exception was thrown during execution in test generation
        try {
            byte byte6 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, (int) (byte) 1, (byte) 10, (int) 'a', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
    }

    @Test
    public void test05313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05313");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0((int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 51");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05314");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 11, (int) '#', "h2300000000000", 32, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05315");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000000000000", (int) (short) 100, (short) 1, 49, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05316");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long29 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray6, 10, (int) (short) 0);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 5, byteArray32, (int) (short) 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int40 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray35, 49, 0, (int) '4', (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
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
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
    }

    @Test
    public void test05317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05317");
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
            boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) 0, (-1), booleanArray10, (int) 'a', 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
    public void test05318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05318");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray7, 0, (int) (short) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray15, (int) '2', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray15, (-1), 0);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray21, 13, 5, 3, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 13 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test05319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05319");
        boolean[] booleanArray2 = new boolean[] { true, false };
        char char3 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray2);
        char char5 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray2, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray2, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=2, srcPos=49");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] { true, false });
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '2' + "'", char3 == '2');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '2' + "'", char5 == '2');
    }

    @Test
    public void test05320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05320");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray10, 5, (int) (short) 1);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (byte) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 1, booleanArray10, (int) (short) 257, (int) (byte) -1);
        char char38 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            char char40 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 98);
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '1' + "'", char33 == '1');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '2' + "'", char34 == '2');
        org.junit.Assert.assertNotNull(booleanArray37);
        assertBooleanArrayEquals(booleanArray37, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '4' + "'", char38 == '4');
    }

    @Test
    public void test05321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05321");
        short[] shortArray7 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long12 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray7, (int) 'd', (int) (short) 0);
        int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) '5', (int) '0', 10487362, 0);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) (byte) -1, 10487362, (int) (byte) 1, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long30 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray15, (int) '4', (long) '0', (int) (short) 257, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
    public void test05322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05322");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray19, (int) '1', (int) (byte) -1);
        int int27 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray22, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray22, (int) (short) 1, (-1));
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray22, (int) (byte) 1, (int) (short) -1);
        long long38 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray33, 100, (long) 49, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray33, (int) 'c', (int) '4');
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
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 49L + "'", long38 == 49L);
    }

    @Test
    public void test05323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05323");
        byte[] byteArray2 = null;
        byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 32, byteArray2, 10487362, 0);
        org.junit.Assert.assertNull(byteArray5);
    }

    @Test
    public void test05324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05324");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        int int36 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray28, 0, (int) ' ', 97, 0);
        byte[] byteArray39 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray28, 97, (-1));
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray42 = org.apache.commons.lang3.Conversion.longToByteArray((long) 4, 35, byteArray39, (int) '2', 48);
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
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 32 + "'", int36 == 32);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05325");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('2');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 10, 100, booleanArray3, 32, 0);
        java.lang.Class<?> wildcardClass7 = booleanArray6.getClass();
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, false, true, false });
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test05326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05326");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h500000000000", (int) (byte) -1, (byte) 1, 0, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05327");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray8, (int) 'b', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short22 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, 48, (short) 257, (int) (short) 257, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test05328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05328");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            short short13 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, 52, (short) (byte) 1, 52, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '2' + "'", char8 == '2');
    }

    @Test
    public void test05329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05329");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray9, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        long long19 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray9, (int) 'b', 0L, 0, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) (byte) 1, byteArray9, 2, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray(24L, 97, byteArray9, 0, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 100L + "'", long14 == 100L);
        org.junit.Assert.assertTrue("'" + long19 + "' != '" + 0L + "'", long19 == 0L);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
    }

    @Test
    public void test05330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05330");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 4, (long) 2, (int) (byte) 100, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05331");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray8, 10, (int) (short) -1);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray11, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray11, 3, (int) (short) 257, (int) (short) 0, (int) ' ');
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
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '5' + "'", char13 == '5');
    }

    @Test
    public void test05332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05332");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(11, (int) '4', booleanArray5, 48, (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        // The following exception was thrown during execution in test generation
        try {
            byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray5, 13, (byte) -1, 0, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'd' + "'", char13 == 'd');
    }

    @Test
    public void test05333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05333");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        int int12 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 10, (int) '5', (int) (short) 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.longToBinary(98L, (int) (byte) 1, booleanArray6, (int) (short) 10, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 53 + "'", int12 == 53);
    }

    @Test
    public void test05334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05334");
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
            char char37 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 32 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + byte35 + "' != '" + (byte) 0 + "'", byte35 == (byte) 0);
    }

    @Test
    public void test05335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05335");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 52 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '4' + "'", char22 == '4');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
    }

    @Test
    public void test05336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05336");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 10487362, (byte) 0, 12, (int) (byte) -1);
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
    }

    @Test
    public void test05337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05337");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 0);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char32 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 0);
        java.lang.Class<?> wildcardClass33 = booleanArray8.getClass();
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '1' + "'", char27 == '1');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '4' + "'", char30 == '4');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '1' + "'", char32 == '1');
        org.junit.Assert.assertNotNull(wildcardClass33);
    }

    @Test
    public void test05338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05338");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("23000000000", (int) '5', (int) (short) 10, 49, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05339");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray0, (int) (byte) 1, (int) (short) 257, 50, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05340");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("c", (int) 'd', (int) '5', 98, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05341");
        int[] intArray7 = new int[] { '5' };
        int[] intArray10 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray7, (-1), (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray7, (int) (short) 1, 0);
        int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray((long) '8', (int) '4', intArray13, (int) (byte) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) (short) 257, 17L, 97, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray10);
        org.junit.Assert.assertArrayEquals(intArray10, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray16);
        org.junit.Assert.assertArrayEquals(intArray16, new int[] { 53 });
    }

    @Test
    public void test05342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05342");
        byte[] byteArray2 = new byte[] { (byte) 0, (byte) 100 };
        // The following exception was thrown during execution in test generation
        try {
            int int7 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (short) 100, 12, (int) '4', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 0, (byte) 100 });
    }

    @Test
    public void test05343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05343");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h500000000000", (int) 'd', (int) '5', 48, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05344");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray2, 52, (int) (byte) 0);
        short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long25 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray2, 35, (long) (byte) -1, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short30 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) '6', (short) (byte) 10, (int) '5', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + long25 + "' != '" + (-1L) + "'", long25 == (-1L));
    }

    @Test
    public void test05345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05345");
        byte[] byteArray10 = new byte[] {};
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray10, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray10, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray10, 52, (int) (byte) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray23, 0, (int) (short) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray(100, 50, byteArray26, (int) 'a', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) 99, 49, byteArray26, (int) (byte) 0, 0);
        short short37 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray32, (int) '0', (short) (byte) -1, 2, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray40 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 48, byteArray32, (int) '0', (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) -1 + "'", short15 == (short) -1);
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) 0 + "'", short20 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertTrue("'" + short37 + "' != '" + (short) -1 + "'", short37 == (short) -1);
    }

    @Test
    public void test05346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05346");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray8, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray8, 10, 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray22, 100, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short30 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray22, 2, (short) 0, 10487362, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05347");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 10, (int) (byte) 10, "0", 10, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05348");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray5, (-1), (int) (short) -1);
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray(4L, 10, intArray5, (int) (byte) 10, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 100L + "'", long18 == 100L);
    }

    @Test
    public void test05349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05349");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        short short30 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, (int) (short) -1, (short) (byte) 0, 98, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int35 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, 99, 4, 52, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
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
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
        org.junit.Assert.assertTrue("'" + short30 + "' != '" + (short) 0 + "'", short30 == (short) 0);
    }

    @Test
    public void test05350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05350");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        java.lang.Class<?> wildcardClass21 = booleanArray6.getClass();
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '0' + "'", char19 == '0');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test05351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05351");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray8, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int28 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, 50, (int) '4', 8, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05352");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, 13, "c", 11, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05353");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        int int28 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) -1, 50, shortArray12, 32, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int36 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray31, (int) (byte) 10, 3, 98, 4);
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
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 1 + "'", int28 == 1);
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test05354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05354");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray18, (int) 'b', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray(1, 4, byteArray24, (int) (byte) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray24, 99, (long) 32, (-1), 5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 99 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test05355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05355");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, 53, booleanArray8, (int) 'b', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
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
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'b' + "'", char15 == 'b');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'd' + "'", char16 == 'd');
    }

    @Test
    public void test05356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05356");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.intToBinary(11, 0, booleanArray10, (int) (byte) 1, 48);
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
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '0' + "'", char25 == '0');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '4' + "'", char30 == '4');
    }

    @Test
    public void test05357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05357");
        java.util.UUID uUID2 = null;
        byte[] byteArray7 = new byte[] {};
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray7, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray10, (-1), (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray13, 98, (long) '2', 0, (int) (short) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray13, 0, (int) (short) 0);
        short short26 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray21, (int) (short) 10, (short) (byte) 10, (int) (short) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray29 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, (int) (short) 1, byteArray21, (int) (short) 10, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
        org.junit.Assert.assertTrue("'" + short26 + "' != '" + (short) 10 + "'", short26 == (short) 10);
    }

    @Test
    public void test05358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05358");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        int int28 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) ' ', (int) (short) 257, shortArray12, 97, 0);
        long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 6, 0L, 10487362, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) '2', (long) 1, (int) '5', 4);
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
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 0L + "'", long36 == 0L);
    }

    @Test
    public void test05359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05359");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray12, (int) (short) 100, 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray15, 0, (long) (short) 1, 0, 1);
        long long25 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray15, 48, (long) (short) 0, (int) '0', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, 98, (int) (byte) -1, 0, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] {});
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 1L + "'", long20 == 1L);
        org.junit.Assert.assertTrue("'" + long25 + "' != '" + 0L + "'", long25 == 0L);
    }

    @Test
    public void test05360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05360");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000000000000", 48, (byte) -16, (int) (short) 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05361");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 2);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            int int15 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, (int) 'c', 52, (int) '1', (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '1' + "'", char9 == '1');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '4' + "'", char10 == '4');
    }

    @Test
    public void test05362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05362");
        java.util.UUID uUID0 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray11, 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray19, (int) '2', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray19, (int) 'b', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray(1, 4, byteArray25, (int) (byte) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray25, (int) 'a', (int) (byte) 100);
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
    public void test05363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05363");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, 52, (long) 10, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int21 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray11, (int) '5', 3, 0, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 53 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 10L + "'", long16 == 10L);
    }

    @Test
    public void test05364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05364");
        short[] shortArray8 = new short[] {};
        int int13 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray8, (int) (short) 1, (int) (byte) 0);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray16, (int) (short) 100, 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray19, 1, (int) (byte) 0);
        long long32 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray27, (int) '6', (long) (short) 10, 6, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray35 = org.apache.commons.lang3.Conversion.longToShortArray(17L, (int) (byte) -16, shortArray27, 49, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 10L + "'", long32 == 10L);
    }

    @Test
    public void test05365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05365");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray20, (int) 'b', 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray(1, 4, byteArray26, (int) (byte) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, 2, byteArray29, (int) '2', 49);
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
    public void test05366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05366");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 32, booleanArray10, 98, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, (int) '1', booleanArray10, 52, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
    public void test05367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05367");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '4', 32, "0", 0, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05368");
        byte[] byteArray0 = new byte[] {};
        short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        // The following exception was thrown during execution in test generation
        try {
            int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray0, 2, (int) '#', 0, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
    }

    @Test
    public void test05369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05369");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("ff", 48, (byte) 100, (int) '#', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05370");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'a', (int) (byte) 10, byteArray31, 32, 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray((long) ' ', 5, byteArray31, 32, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int42 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray37, (int) '5', 0, 52, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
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
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05371");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(0, (int) 'a', "00000000000", 50, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "00000000000" + "'", str5, "00000000000");
    }

    @Test
    public void test05372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05372");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", 0, 4, (int) 'c', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05373");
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
            byte[] byteArray52 = org.apache.commons.lang3.Conversion.longToByteArray((long) 6, 257, byteArray43, 52, 8);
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
    public void test05374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05374");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary(11, (int) '4', booleanArray7, 48, (int) (byte) 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -1, (int) 'b', booleanArray7, (int) (byte) -1, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'd' + "'", char15 == 'd');
    }

    @Test
    public void test05375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05375");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 97, (byte) 100, (int) (short) 257, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, (int) (byte) 1, booleanArray8, 52, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 100 + "'", byte13 == (byte) 100);
    }

    @Test
    public void test05376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05376");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        byte[] byteArray8 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray5, (int) (short) -1, (int) (byte) 0);
        long long13 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, (int) 'b', 0L, 0, (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) (byte) 1, byteArray8, 2, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray8, 1, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 100L + "'", long13 == 100L);
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 0L + "'", long18 == 0L);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
    }

    @Test
    public void test05377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05377");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray31, 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) 'd', booleanArray31, (int) (byte) -16, (int) '1');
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
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '1' + "'", char36 == '1');
    }

    @Test
    public void test05378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05378");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'a', (int) (byte) 10, byteArray29, 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short37 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray32, 10, (short) 257, 48, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test05379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05379");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray7, 0, (int) (short) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray7, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray7, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID23 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray21, 49);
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
    public void test05380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05380");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, 98, booleanArray10, 0, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '0' + "'", char25 == '0');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
    }

    @Test
    public void test05381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05381");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray0, 98, 48L, (int) (short) 1, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05382");
        java.util.UUID uUID2 = null;
        java.util.UUID uUID5 = null;
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, 0, 2, (int) ' ', 52);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID5, byteArray6, 4, 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 0, (short) 1, (int) 'a', (int) 'b');
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray(100, 48, byteArray6, (int) '2', (int) (short) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray27, (int) '#', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray(8L, (int) (short) 257, byteArray27, (int) 'b', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) -1 + "'", short11 == (short) -1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertTrue("'" + short24 + "' != '" + (short) 1 + "'", short24 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
    }

    @Test
    public void test05383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05383");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 0);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        java.lang.Class<?> wildcardClass33 = booleanArray8.getClass();
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '1' + "'", char27 == '1');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '4' + "'", char30 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '1' + "'", char31 == '1');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '2' + "'", char32 == '2');
        org.junit.Assert.assertNotNull(wildcardClass33);
    }

    @Test
    public void test05384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05384");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray10, 5, (int) (short) 1);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (byte) 0);
        long long34 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, 48, (long) 6, (int) '1', 0);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char37 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.longToBinary((long) 5, (int) (byte) 100, booleanArray10, (int) '#', 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 6L + "'", long34 == 6L);
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '1' + "'", char37 == '1');
    }

    @Test
    public void test05385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05385");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('a');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            byte byte8 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, 97, (byte) -16, (int) (byte) 0, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'a' + "'", char2 == 'a');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '5' + "'", char3 == '5');
    }

    @Test
    public void test05386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05386");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray8, 10, (int) (short) -1);
        byte byte28 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray23, (int) 'c', (byte) 100, (int) (short) -1, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray23, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: -1 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + byte28 + "' != '" + (byte) 100 + "'", byte28 == (byte) 100);
    }

    @Test
    public void test05387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05387");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray(1, (int) (short) 0, shortArray12, (int) (byte) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.longToShortArray((long) 8, (int) '5', shortArray12, 10487362, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 1L + "'", long20 == 1L);
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test05388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05388");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34, 2);
        char char38 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray41 = org.apache.commons.lang3.Conversion.intToBinary(99, 97, booleanArray34, (int) '2', (-1));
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
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '0' + "'", char37 == '0');
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '2' + "'", char38 == '2');
    }

    @Test
    public void test05389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05389");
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
        java.lang.Class<?> wildcardClass37 = booleanArray30.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass37);
    }

    @Test
    public void test05390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05390");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(50, (int) '3', "0", 10487362, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05391");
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
            char char37 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: -16 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
    public void test05392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05392");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, (int) 'c', "0", (int) (short) 257, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05393");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        java.lang.Class<?> wildcardClass33 = booleanArray29.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass33);
    }

    @Test
    public void test05394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05394");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray3, (int) (byte) 100, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray3, 52, (byte) 0, (int) (short) 1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
    }

    @Test
    public void test05395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05395");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("23000000000", 98, (long) 3, (int) '0', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05396");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 0, (int) (short) 10, "3", (int) (byte) 0, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05397");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((int) '#', (int) 'd', shortArray10, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 2, 1553L, (int) '4', (int) (byte) 10);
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
    }

    @Test
    public void test05398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05398");
        int[] intArray7 = new int[] { (short) 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray7, (int) (byte) 0, (int) (byte) -1);
        int[] intArray18 = org.apache.commons.lang3.Conversion.longToIntArray((long) 32, 10, intArray15, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10487362, 53, intArray15, (int) (byte) -16, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10L + "'", long12 == 10L);
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray18);
        org.junit.Assert.assertArrayEquals(intArray18, new int[] { 100 });
    }

    @Test
    public void test05399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05399");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("c", (int) '8', (long) (short) 100, (int) (byte) 100, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05400");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, 0, "00000000000", (int) (byte) 1, (int) (byte) -1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "00000000000" + "'", str5, "00000000000");
    }

    @Test
    public void test05401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05401");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, (int) (short) 257, booleanArray3, 5, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'd' + "'", char4 == 'd');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '6' + "'", char6 == '6');
    }

    @Test
    public void test05402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05402");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray13, (int) 'a', (byte) 10, (-1), 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray13);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray13, 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray13);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) (byte) 100, booleanArray13, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte32 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray13, (int) 'd', (byte) -16, 100, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + byte18 + "' != '" + (byte) 10 + "'", byte18 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + 'b' + "'", char19 == 'b');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'b' + "'", char20 == 'b');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + 'd' + "'", char22 == 'd');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + 'd' + "'", char23 == 'd');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + 'b' + "'", char24 == 'b');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { true, false, true, true });
    }

    @Test
    public void test05403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05403");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        short short26 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long31 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray8, 10, (int) (short) 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 5, byteArray34, (int) (short) 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray40 = org.apache.commons.lang3.Conversion.intToByteArray(10487362, (int) '2', byteArray34, (int) (byte) -16, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) -1 + "'", short13 == (short) -1);
        org.junit.Assert.assertTrue("'" + short18 + "' != '" + (short) 0 + "'", short18 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertTrue("'" + short26 + "' != '" + (short) 0 + "'", short26 == (short) 0);
        org.junit.Assert.assertTrue("'" + long31 + "' != '" + (-1L) + "'", long31 == (-1L));
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
    }

    @Test
    public void test05404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05404");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h0000000000", 100, (short) 0, 35, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05405");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        short short18 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, (int) (short) 1, (short) 1, 8, (int) (byte) 1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            long long24 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, 0, (long) 13, 12, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + short18 + "' != '" + (short) 257 + "'", short18 == (short) 257);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
    }

    @Test
    public void test05406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05406");
        java.util.UUID uUID2 = null;
        byte[] byteArray3 = new byte[] {};
        short short8 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, 0, 2, (int) ' ', 52);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray3, 4, 0);
        short short21 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (byte) 0, (short) 1, (int) 'a', (int) 'b');
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray(100, 48, byteArray3, (int) '2', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short29 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray24, (int) 'a', (short) (byte) 1, 0, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) -1 + "'", short8 == (short) -1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 2 + "'", int13 == 2);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertTrue("'" + short21 + "' != '" + (short) 1 + "'", short21 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
    }

    @Test
    public void test05407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05407");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("23000000000", 10487362, (long) (short) -1, (int) (short) 257, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05408");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("23000000000", 11, (byte) 10, 98, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05409");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        long long40 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray34, (int) (byte) 1, (long) '2', (int) (byte) -1, (int) (byte) 0);
        boolean[] booleanArray43 = org.apache.commons.lang3.Conversion.longToBinary((long) 97, 10, booleanArray34, 50, (-1));
        // The following exception was thrown during execution in test generation
        try {
            char char45 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray43, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 49 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + long40 + "' != '" + 50L + "'", long40 == 50L);
        org.junit.Assert.assertNotNull(booleanArray43);
        assertBooleanArrayEquals(booleanArray43, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05410");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, 8, "h0000000000", (int) (short) 0, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05411");
        int[] intArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray0, 0, 24L, 0, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05412");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 0, 98, "h230000000000f", 11, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05413");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray18, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) 'd', byteArray24, 10487362, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
    public void test05414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05414");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray10, 48, 0);
        long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 10487362, 6L, 3, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int31 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 8, 11, (int) '6', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 6L + "'", long26 == 6L);
    }

    @Test
    public void test05415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05415");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        // The following exception was thrown during execution in test generation
        try {
            char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=35");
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
    }

    @Test
    public void test05416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05416");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', (int) '8', booleanArray12, (int) 'b', (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.longToBinary((long) 10487362, (int) '5', booleanArray32, 2, (int) '6');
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '8' + "'", char29 == '8');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '4' + "'", char33 == '4');
    }

    @Test
    public void test05417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05417");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            short short20 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray12, 5, (short) (byte) 100, 1, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 5 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'b' + "'", char13 == 'b');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + 'd' + "'", char14 == 'd');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'd' + "'", char15 == 'd');
    }

    @Test
    public void test05418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05418");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID5 = null;
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID5, byteArray8, (int) '1', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '1', byteArray8, 52, (int) (byte) 0);
        short short29 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray24, 100, (short) 0, (int) (short) -1, 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, (int) (short) 0, byteArray24, 4, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray24, (int) 'a', 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + short29 + "' != '" + (short) 0 + "'", short29 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test05419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05419");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('5');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            byte byte7 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, (int) (short) 1, (byte) -16, (int) '1', 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'a' + "'", char2 == 'a');
    }

    @Test
    public void test05420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05420");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h500000000000", 1, (byte) 100, (int) '5', 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05421");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray3, (int) (byte) 100, 0);
        short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, 1, (short) (byte) 100, (int) (byte) 10, (int) (short) -1);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, (int) '8', (int) '1', (int) '#', 12);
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
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'b' + "'", char13 == 'b');
    }

    @Test
    public void test05422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05422");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, (int) 'b', "0", (int) '6', 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05423");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char32 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.longToBinary((long) 97, (int) (byte) 0, booleanArray12, (int) '6', 49);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 54 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '0' + "'", char32 == '0');
    }

    @Test
    public void test05424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05424");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 10, (int) 'c', booleanArray3, 49, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
    }

    @Test
    public void test05425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05425");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 'c', (int) '2', "23000000000", 49, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05426");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray22);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray22, 4);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray22, (int) (short) 0);
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '1' + "'", char25 == '1');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
    }

    @Test
    public void test05427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05427");
        short[] shortArray6 = new short[] { (byte) -1, (byte) 10 };
        long long11 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray6, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', (int) '8', shortArray6, (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray17 = org.apache.commons.lang3.Conversion.longToShortArray((long) (short) 257, 97, shortArray6, (int) (byte) 0, (int) (byte) 100);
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
    public void test05428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05428");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray8, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short28 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, 10, (short) (byte) 1, 99, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
    }

    @Test
    public void test05429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05429");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        byte[] byteArray8 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray5, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray11 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray8, (-1), (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray11, 98, (long) '2', 0, (int) (short) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray11, 0, (int) (short) 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray19, (int) 'd', (short) 0, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID26 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray19, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 50L + "'", long16 == 50L);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertTrue("'" + short24 + "' != '" + (short) 0 + "'", short24 == (short) 0);
    }

    @Test
    public void test05430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05430");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        byte[] byteArray8 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray5, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray11 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray8, (-1), (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, 0, 0L, 8, 50);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray8, 98, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 0L + "'", long16 == 0L);
    }

    @Test
    public void test05431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05431");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, (int) '0', "h0000000000", 10487362, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05432");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 100, 48, "h5000000000", (int) (short) 257, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05433");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, 10, byteArray4, (int) (short) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID14 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray12, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
    public void test05434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05434");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        // The following exception was thrown during execution in test generation
        try {
            short short18 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray5, 5, (short) (byte) -1, (int) 'b', (int) (short) 100);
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
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'b' + "'", char13 == 'b');
    }

    @Test
    public void test05435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05435");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -16, (int) ' ', "h0000000000", (int) '5', (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05436");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 0, (long) (byte) 10, 11, (int) '2');
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'd', (int) '0', byteArray7, (int) (short) 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long20 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray15, 35, (long) 98, 99, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
    public void test05437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05437");
        java.util.UUID uUID0 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray11, 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray19, (int) '2', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray19, (int) 'a', (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray25, 13, (int) (short) -1);
        long long33 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray28, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray28, 35, (int) (short) -1);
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
    }

    @Test
    public void test05438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05438");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, 0, "0", 0, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05439");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", (int) (byte) -16, (-1), 12, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05440");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 1, 8, "h2300000000000", 97, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05441");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray8, (int) 'b', (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 100 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
    }

    @Test
    public void test05442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05442");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        long long11 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray5, (int) 'd', 100L, 0, 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray5, 0, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, (int) (byte) -16, booleanArray5, (int) (short) 257, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'd' + "'", char16 == 'd');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'b' + "'", char17 == 'b');
    }

    @Test
    public void test05443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05443");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray3, 0, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        long long13 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray7, (int) (short) 100, 97L, (int) ' ', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=257");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 97L + "'", long13 == 97L);
    }

    @Test
    public void test05444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05444");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char21 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 49 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '2' + "'", char18 == '2');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
    }

    @Test
    public void test05445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05445");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray(11, (int) (byte) 10, shortArray14, 1, (int) (byte) 0);
        long long38 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, 5, 54L, 35, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'd', (-1), shortArray14, 0, (int) '6');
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
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 54L + "'", long38 == 54L);
    }

    @Test
    public void test05446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05446");
        short[] shortArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray5 = org.apache.commons.lang3.Conversion.longToShortArray(49L, (int) '8', shortArray2, (int) 'd', 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05447");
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
        byte[] byteArray52 = org.apache.commons.lang3.Conversion.longToByteArray((long) 98, (int) ' ', byteArray49, 0, (-1));
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID54 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray52, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
    public void test05448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05448");
        short[] shortArray12 = new short[] {};
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray12, (int) (short) 1, (int) (byte) 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray20, (int) (short) 100, 0);
        int int28 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray23, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray23, 1, (int) (byte) 0);
        short[] shortArray34 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray31, (int) '0', (int) (short) -1);
        short[] shortArray37 = org.apache.commons.lang3.Conversion.intToShortArray(97, 53, shortArray34, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray40 = org.apache.commons.lang3.Conversion.intToShortArray(13, (int) '#', shortArray37, 0, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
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
    }

    @Test
    public void test05449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05449");
        short[] shortArray11 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray11, (int) 'd', (int) (short) 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) '5', (int) '0', 10487362, 0);
        int int29 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) (byte) -1, 10487362, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.intToShortArray(8, 32, shortArray19, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray35 = org.apache.commons.lang3.Conversion.longToShortArray(10487362L, 11, shortArray19, (int) 'd', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 1L + "'", long16 == 1L);
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 48 + "'", int24 == 48);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 10487362 + "'", int29 == 10487362);
        org.junit.Assert.assertNotNull(shortArray32);
        org.junit.Assert.assertArrayEquals(shortArray32, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
    }

    @Test
    public void test05450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05450");
        short[] shortArray12 = new short[] {};
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray12, (int) (short) 1, (int) (byte) 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray20, (int) (short) 100, 0);
        int int28 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray23, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray23, 1, (int) (byte) 0);
        short[] shortArray34 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray31, (int) '0', (int) (short) -1);
        short[] shortArray37 = org.apache.commons.lang3.Conversion.intToShortArray(97, 53, shortArray34, (int) (short) 1, 0);
        long long42 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray34, (int) 'b', (long) 5, (int) (short) -1, (-1));
        short[] shortArray45 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'd', 13, shortArray34, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int50 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray34, 97, (int) '8', (-1), 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + long42 + "' != '" + 5L + "'", long42 == 5L);
        org.junit.Assert.assertNotNull(shortArray45);
        org.junit.Assert.assertArrayEquals(shortArray45, new short[] {});
    }

    @Test
    public void test05451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05451");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray0, (int) '5', 0L, 257, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05452");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", 48, (long) (short) 257, (int) '6', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05453");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(17L, (int) 'a', "h5000000000", 11, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05454");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(12, (int) '8', "8c004100000", 0, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05455");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -16, (int) (byte) -1, "h2300000000000", (int) (byte) -16, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05456");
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
        char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        char char42 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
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
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '2' + "'", char41 == '2');
        org.junit.Assert.assertTrue("'" + char42 + "' != '" + '2' + "'", char42 == '2');
    }

    @Test
    public void test05457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05457");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray13, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray13);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray13);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 1, 98, booleanArray13, 10, 97);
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
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'd' + "'", char15 == 'd');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'b' + "'", char16 == 'b');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'b' + "'", char17 == 'b');
    }

    @Test
    public void test05458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05458");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (byte) 1, booleanArray3, 5, (-1));
        // The following exception was thrown during execution in test generation
        try {
            char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 100 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
    }

    @Test
    public void test05459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05459");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(5, 3, "23000000000", 11, (int) (short) 1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "230000000000" + "'", str5, "230000000000");
    }

    @Test
    public void test05460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05460");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray13, (int) '1', (int) (byte) -1);
        int int21 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray13, 10487362, 52, (int) (short) -1, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray13, 6, (int) (byte) 100, (int) '5', (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 52 + "'", int21 == 52);
    }

    @Test
    public void test05461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05461");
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
        byte[] byteArray52 = org.apache.commons.lang3.Conversion.longToByteArray((long) 98, (int) ' ', byteArray49, 0, (-1));
        // The following exception was thrown during execution in test generation
        try {
            int int57 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray49, (int) '2', (int) '1', (int) (short) -1, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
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
    public void test05462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05462");
        boolean[] booleanArray4 = new boolean[] { true, false };
        char char5 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray4);
        char char7 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray4, 0);
        boolean[] booleanArray10 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (short) 100, booleanArray4, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=2, srcPos=0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] { true, false });
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '2' + "'", char5 == '2');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + '2' + "'", char7 == '2');
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, false });
    }

    @Test
    public void test05463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05463");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            short short27 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, 13, (short) 100, 0, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '4' + "'", char22 == '4');
    }

    @Test
    public void test05464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05464");
        boolean[] booleanArray16 = new boolean[] { false, true, false, false, false, false };
        byte byte21 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray16, 1, (byte) 1, 5, 0);
        int int26 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray16, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray16);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray16, (int) '1', 0);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray16, 52, (int) (byte) -1);
        boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray33, (-1), (int) (byte) 0);
        char char38 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray33, 0);
        char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray33);
        boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.shortToBinary((short) 100, (int) (byte) 10, booleanArray33, 8, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray45 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) '#', booleanArray33, 2, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray16);
        assertBooleanArrayEquals(booleanArray16, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte21 + "' != '" + (byte) 1 + "'", byte21 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 52 + "'", int26 == 52);
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray36);
        assertBooleanArrayEquals(booleanArray36, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '0' + "'", char38 == '0');
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '2' + "'", char39 == '2');
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05465");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        char char7 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, (int) (byte) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.longToBinary((long) 4, 35, booleanArray3, (int) '4', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'd' + "'", char4 == 'd');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'b' + "'", char5 == 'b');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'd' + "'", char8 == 'd');
    }

    @Test
    public void test05466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05466");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray13, (int) 'a', (byte) 10, (-1), 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray13);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray13, 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray13);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) (byte) 100, booleanArray13, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray27, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -13 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + byte18 + "' != '" + (byte) 10 + "'", byte18 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + 'b' + "'", char19 == 'b');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'b' + "'", char20 == 'b');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + 'd' + "'", char22 == 'd');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + 'd' + "'", char23 == 'd');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + 'b' + "'", char24 == 'b');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { true, false, true, true });
    }

    @Test
    public void test05467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05467");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) '5', (int) (byte) -16, "3", (int) (short) 257, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 257 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05468");
        byte[] byteArray3 = new byte[] { (byte) -1 };
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray6 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, 50, byteArray3, 8, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) -1 });
    }

    @Test
    public void test05469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05469");
        boolean[] booleanArray18 = new boolean[] { false, true, false, false, false, false };
        byte byte23 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray18, 1, (byte) 1, 5, 0);
        int int28 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray18, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray18);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray18, (int) '1', 0);
        boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray18, 52, (int) (byte) -1);
        boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray35, (int) (short) 100, 0);
        char char39 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray38);
        char char40 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray38);
        char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray38);
        boolean[] booleanArray44 = org.apache.commons.lang3.Conversion.longToBinary((long) '0', (int) '5', booleanArray38, 1, (int) (byte) 0);
        boolean[] booleanArray47 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 53, booleanArray38, 0, (int) (byte) 0);
        byte byte52 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray38, (int) '1', (byte) 10, 8, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray55 = org.apache.commons.lang3.Conversion.intToBinary((int) '1', (int) (byte) -16, booleanArray38, (int) (byte) -1, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray18);
        assertBooleanArrayEquals(booleanArray18, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte23 + "' != '" + (byte) 1 + "'", byte23 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 52 + "'", int28 == 52);
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray35);
        assertBooleanArrayEquals(booleanArray35, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray38);
        assertBooleanArrayEquals(booleanArray38, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '0' + "'", char39 == '0');
        org.junit.Assert.assertTrue("'" + char40 + "' != '" + '4' + "'", char40 == '4');
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '2' + "'", char41 == '2');
        org.junit.Assert.assertNotNull(booleanArray44);
        assertBooleanArrayEquals(booleanArray44, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray47);
        assertBooleanArrayEquals(booleanArray47, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte52 + "' != '" + (byte) 10 + "'", byte52 == (byte) 10);
    }

    @Test
    public void test05470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05470");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, (int) 'd', "0", 11, (int) (byte) 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "0" + "'", str5, "0");
    }

    @Test
    public void test05471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05471");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, (int) ' ', booleanArray5, (int) '#', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 100, (int) (byte) 10, booleanArray8, 5, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 5 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
    }

    @Test
    public void test05472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05472");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 48, booleanArray7, (int) (byte) 0, (int) (byte) 0);
        long long19 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray7, (int) 'd', 8L, 0, 0);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 257, 8, booleanArray7, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int27 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray7, 10, (int) (byte) 10, (int) '1', 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + long19 + "' != '" + 8L + "'", long19 == 8L);
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { true, false, true, true });
    }

    @Test
    public void test05473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05473");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, 6, "23000000000", (int) ' ', (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05474");
        short[] shortArray14 = new short[] {};
        int int19 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray14, (int) (short) 1, (int) (byte) 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray22, (int) (short) 100, 0);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray25, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray25, 1, (int) (byte) 0);
        short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray33, (int) '0', (int) (short) -1);
        short[] shortArray39 = org.apache.commons.lang3.Conversion.intToShortArray(97, 53, shortArray36, (int) (short) 1, 0);
        long long44 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray36, (int) 'b', (long) 5, (int) (short) -1, (-1));
        short[] shortArray47 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'd', 13, shortArray36, 0, 0);
        int int52 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray47, 10, 2, 98, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray55 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 0, (int) 'c', shortArray47, 35, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] {});
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 100 + "'", int19 == 100);
        org.junit.Assert.assertNotNull(shortArray22);
        org.junit.Assert.assertArrayEquals(shortArray22, new short[] {});
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] {});
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 97 + "'", int30 == 97);
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] {});
        org.junit.Assert.assertNotNull(shortArray36);
        org.junit.Assert.assertArrayEquals(shortArray36, new short[] {});
        org.junit.Assert.assertNotNull(shortArray39);
        org.junit.Assert.assertArrayEquals(shortArray39, new short[] {});
        org.junit.Assert.assertTrue("'" + long44 + "' != '" + 5L + "'", long44 == 5L);
        org.junit.Assert.assertNotNull(shortArray47);
        org.junit.Assert.assertArrayEquals(shortArray47, new short[] {});
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 2 + "'", int52 == 2);
    }

    @Test
    public void test05475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05475");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 1, 32, shortArray17, 13, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray(0L, 0, shortArray17, 1, 0);
        long long28 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray23, 2, (long) '2', (int) (byte) 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -16, 97, shortArray23, 10487362, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 50L + "'", long28 == 50L);
    }

    @Test
    public void test05476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05476");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("ff", 0, (byte) 100, 3, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05477");
        java.util.UUID uUID2 = null;
        byte[] byteArray3 = new byte[] {};
        short short8 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, 0, 2, (int) ' ', 52);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray3, 4, 0);
        short short21 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (byte) 0, (short) 1, (int) 'a', (int) 'b');
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray(100, 48, byteArray3, (int) '2', (int) (short) 0);
        long long29 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray3, 98, (long) 5, (int) (short) 100, 0);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray3, (int) (short) 0, (long) 8, 35, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            int int39 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, 5, (int) (short) 0, (int) '4', (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) -1 + "'", short8 == (short) -1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 2 + "'", int13 == 2);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertTrue("'" + short21 + "' != '" + (short) 1 + "'", short21 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertTrue("'" + long29 + "' != '" + 5L + "'", long29 == 5L);
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 8L + "'", long34 == 8L);
    }

    @Test
    public void test05478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05478");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, (int) '2', intArray11, (int) (byte) -1, (int) (byte) -1);
        long long27 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray22, 99, (long) (byte) 1, 49, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray30 = org.apache.commons.lang3.Conversion.longToIntArray(53L, (int) (short) 1, intArray22, 32, (int) '2');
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
        org.junit.Assert.assertTrue("'" + long27 + "' != '" + 1L + "'", long27 == 1L);
    }

    @Test
    public void test05479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05479");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            byte byte33 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) (short) -1, (byte) 1, (int) (short) 0, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '1' + "'", char27 == '1');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
    }

    @Test
    public void test05480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05480");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 2);
        // The following exception was thrown during execution in test generation
        try {
            char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=257");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '1' + "'", char9 == '1');
    }

    @Test
    public void test05481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05481");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 0, booleanArray10, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((-16L), 48, booleanArray28, (int) (byte) -16, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '4' + "'", char24 == '4');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test05482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05482");
        int[] intArray7 = new int[] { (short) 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray7, (int) (byte) 0, (int) (byte) -1);
        int[] intArray18 = org.apache.commons.lang3.Conversion.longToIntArray(0L, 0, intArray15, (int) '4', (int) (short) -1);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, 52, intArray15, 5, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long26 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray21, 49, (long) '8', 8, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10L + "'", long12 == 10L);
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray18);
        org.junit.Assert.assertArrayEquals(intArray18, new int[] { 100 });
        org.junit.Assert.assertNotNull(intArray21);
        org.junit.Assert.assertArrayEquals(intArray21, new int[] { 100 });
    }

    @Test
    public void test05483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05483");
        short[] shortArray14 = new short[] {};
        int int19 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray14, (int) (short) 1, (int) (byte) 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray22, (int) (short) 100, 0);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray25, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray25, 1, (int) (byte) 0);
        short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray33, (int) '0', (int) (short) -1);
        short[] shortArray39 = org.apache.commons.lang3.Conversion.intToShortArray(97, 53, shortArray36, (int) (short) 1, 0);
        long long44 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray36, (int) 'b', (long) 5, (int) (short) -1, (-1));
        short[] shortArray47 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'd', 13, shortArray36, 0, 0);
        int int52 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray47, 10, 2, 98, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray55 = org.apache.commons.lang3.Conversion.intToShortArray(257, (int) (byte) -16, shortArray47, 12, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 12 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] {});
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 100 + "'", int19 == 100);
        org.junit.Assert.assertNotNull(shortArray22);
        org.junit.Assert.assertArrayEquals(shortArray22, new short[] {});
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] {});
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 97 + "'", int30 == 97);
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] {});
        org.junit.Assert.assertNotNull(shortArray36);
        org.junit.Assert.assertArrayEquals(shortArray36, new short[] {});
        org.junit.Assert.assertNotNull(shortArray39);
        org.junit.Assert.assertArrayEquals(shortArray39, new short[] {});
        org.junit.Assert.assertTrue("'" + long44 + "' != '" + 5L + "'", long44 == 5L);
        org.junit.Assert.assertNotNull(shortArray47);
        org.junit.Assert.assertArrayEquals(shortArray47, new short[] {});
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 2 + "'", int52 == 2);
    }

    @Test
    public void test05484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05484");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, 10, byteArray4, (int) (short) 0, (int) (short) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) '5', (int) (byte) -1, (int) 'a', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long22 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, 13, (long) 49, (int) (short) 10, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
    }

    @Test
    public void test05485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05485");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray5, 0, 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        short short15 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray5, (int) '#', (short) (byte) 10, (int) (short) 10, (int) (byte) 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5, 3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.intToBinary((int) '5', 100, booleanArray5, 6, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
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
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '0' + "'", char17 == '0');
    }

    @Test
    public void test05486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05486");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray((int) '#', (int) 'd', shortArray12, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.longToShortArray(49L, (-1), shortArray12, 48, 32);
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
    public void test05487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05487");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray0, 0, (long) 50, (int) (short) 1, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05488");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        int int28 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (-1), (int) '4', 4, (int) (short) -1);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            int int34 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, 10, (int) 'c', (int) (byte) 1, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 6");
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
    }

    @Test
    public void test05489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05489");
        java.util.UUID uUID2 = null;
        byte[] byteArray3 = new byte[] {};
        short short8 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, 0, 2, (int) ' ', 52);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray3, 4, 0);
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray16, 0, 1, 13, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) (short) -1, byteArray16, 97, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) -1 + "'", short8 == (short) -1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 2 + "'", int13 == 2);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 1 + "'", int21 == 1);
    }

    @Test
    public void test05490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05490");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] {};
        byte[] byteArray6 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray3, (int) (short) -1, (int) (byte) 0);
        long long11 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, 0, (long) (byte) 10, 11, (int) '2');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) 100, (int) (byte) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray6, 2, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10L + "'", long11 == 10L);
        org.junit.Assert.assertTrue("'" + short16 + "' != '" + (short) 100 + "'", short16 == (short) 100);
    }

    @Test
    public void test05491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05491");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray0, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05492");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        int int28 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) 'd', (int) (byte) -1, (int) (short) -1, (int) (short) 0);
        short short33 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, 0, (short) (byte) 1, 8, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, 49, byteArray7, 12, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertTrue("'" + short33 + "' != '" + (short) 1 + "'", short33 == (short) 1);
    }

    @Test
    public void test05493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05493");
        java.util.UUID uUID8 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID8, byteArray11, (int) '1', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray11, (int) '2', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray11, 0, 2);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.intToByteArray((int) '4', (-1), byteArray11, (int) '1', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, 53, byteArray33, 0, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 0, (byte) 0 });
    }

    @Test
    public void test05494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05494");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000000000000", (int) (short) 10, 48, (int) (short) -1, 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 48 + "'", int5 == 48);
    }

    @Test
    public void test05495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05495");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 257 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test05496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05496");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray0, (int) (short) 100, 11, (int) '2', 98);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05497");
        short[] shortArray9 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long14 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray9, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray9, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray((long) '6', 2, shortArray9, 10487362, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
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
    public void test05498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05498");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, 2, "", (int) '6', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05499");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID7 = null;
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID7, byteArray10, (int) '1', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '1', byteArray10, 52, (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray(48, 52, byteArray26, (int) '5', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 100, (int) '6', byteArray26, (int) '#', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray26, 12, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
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
    public void test05500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest10.test05500");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray13, 52, (long) 10, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray(10487362L, (int) ' ', shortArray13, (int) 'd', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 10L + "'", long18 == 10L);
    }
}

