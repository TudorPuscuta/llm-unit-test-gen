package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ConversionRandoopTest17 {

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
    public void test08501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08501");
        short[] shortArray8 = new short[] {};
        int int13 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray8, (int) (short) 1, (int) (byte) 0);
        int int21 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray16, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray24 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray16, 4, (int) (byte) -1);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.intToShortArray(100, (int) '#', shortArray24, (int) '8', (-1));
        int int32 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray24, 98, 5, 32, (-1));
        short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 11, shortArray24, 52, (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            long long40 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray35, 5, 0L, (int) (byte) 1, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] {});
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] {});
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 100 + "'", int21 == 100);
        org.junit.Assert.assertNotNull(shortArray24);
        org.junit.Assert.assertArrayEquals(shortArray24, new short[] {});
        org.junit.Assert.assertNotNull(shortArray27);
        org.junit.Assert.assertArrayEquals(shortArray27, new short[] {});
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 5 + "'", int32 == 5);
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] {});
    }

    @Test
    public void test08502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08502");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("00000000000", 97, (short) (byte) -1, 0, (-16));
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
    }

    @Test
    public void test08503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08503");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray18, (int) 'a', (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray24, (int) ' ', 0);
        short short32 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray24, 1, (short) -1, 52, (int) (short) -16);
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
        org.junit.Assert.assertTrue("'" + short32 + "' != '" + (short) -1 + "'", short32 == (short) -1);
    }

    @Test
    public void test08504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08504");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('4');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, (int) (byte) 0);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '4' + "'", char5 == '4');
    }

    @Test
    public void test08505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08505");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 5);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray10, 98, (int) (byte) 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 99, booleanArray25, 5, (int) (byte) -16);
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
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '0' + "'", char26 == '0');
    }

    @Test
    public void test08506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08506");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 100, booleanArray13, (int) (short) 1, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray13);
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray16);
        assertBooleanArrayEquals(booleanArray16, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'b' + "'", char17 == 'b');
    }

    @Test
    public void test08507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08507");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray7, (-1), (int) (byte) 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray10, 98, (long) '2', 0, (int) (short) -1);
        long long20 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray10, 13, 56L, 98, 0);
        long long25 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray10, 48, (long) 'a', 4, (int) (byte) 0);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 50L + "'", long15 == 50L);
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 56L + "'", long20 == 56L);
        org.junit.Assert.assertTrue("'" + long25 + "' != '" + 97L + "'", long25 == 97L);
    }

    @Test
    public void test08508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08508");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray10 = org.apache.commons.lang3.Conversion.longToBinary(51L, (int) (byte) -1, booleanArray5, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (byte) 0, booleanArray10, (int) '2', (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, false, true, true });
    }

    @Test
    public void test08509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08509");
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
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (byte) 0, booleanArray10, 49, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=49");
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
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '4' + "'", char34 == '4');
        org.junit.Assert.assertNotNull(booleanArray37);
        assertBooleanArrayEquals(booleanArray37, new boolean[] { false, true, false, false, false, true });
    }

    @Test
    public void test08510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08510");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, 5);
        long long24 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray12, 98, (int) (byte) 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray27);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 0, 52, booleanArray27, (int) ' ', (int) (short) 0);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray31);
        boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 23, 8, booleanArray31, 12, 0);
        char char36 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray35);
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '0' + "'", char19 == '0');
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 100L + "'", long24 == 100L);
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '2' + "'", char28 == '2');
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '2' + "'", char32 == '2');
        org.junit.Assert.assertNotNull(booleanArray35);
        assertBooleanArrayEquals(booleanArray35, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
    }

    @Test
    public void test08511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08511");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("23000000000", (int) (byte) 1, (byte) 0, (int) 'b', 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08512");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 100, (long) '1', 10, 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) -16, byteArray4, (int) (short) 10, (int) (byte) -1);
        long long30 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (byte) 0, (long) (byte) 10, (int) (short) -1, 10487362);
        // The following exception was thrown during execution in test generation
        try {
            long long35 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (byte) 23, (long) 'd', 11, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 23 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) -1 + "'", short9 == (short) -1);
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 0 + "'", short14 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 49L + "'", long22 == 49L);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertTrue("'" + long30 + "' != '" + 10L + "'", long30 == 10L);
    }

    @Test
    public void test08513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08513");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('8');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char5 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '1' + "'", char2 == '1');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '1' + "'", char3 == '1');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '1' + "'", char4 == '1');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '1' + "'", char5 == '1');
    }

    @Test
    public void test08514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08514");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray7, (-1), (int) (byte) 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray10, 98, (long) '2', 0, (int) (short) -1);
        short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray10, 48, (short) (byte) 100, (int) 'd', (int) (short) 0);
        int int25 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, 35, 4, (int) (short) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int30 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, 35, 23, (-1), 98);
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
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) 100 + "'", short20 == (short) 100);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 4 + "'", int25 == 4);
    }

    @Test
    public void test08515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08515");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("000000ffffffffff", (int) (byte) 23, 0, 12, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08516");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray16, (int) (short) 1, (int) (short) -1);
        int int32 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray16, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray(11, (int) (byte) 10, shortArray16, 1, (int) (byte) 0);
        short[] shortArray38 = org.apache.commons.lang3.Conversion.longToShortArray((long) 50, 2, shortArray35, (int) (short) -16, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.intToShortArray((int) '#', 53, shortArray35, (int) (short) -1, (int) (short) 1);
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
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 1 + "'", int32 == 1);
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray38);
        org.junit.Assert.assertArrayEquals(shortArray38, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test08517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08517");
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
        char char39 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        long long44 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray32, 50, (long) '0', 12, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int49 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray32, 32, 6, (-1), (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '0' + "'", char39 == '0');
        org.junit.Assert.assertTrue("'" + long44 + "' != '" + 48L + "'", long44 == 48L);
    }

    @Test
    public void test08518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08518");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(97, (int) (short) 0, "hi!", 3, (int) (byte) 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test08519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08519");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("0", (int) (short) 257, 23, (int) (byte) 100, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08520");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) -1, (-16), "8c004100000", (int) 'b', (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08521");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        long long19 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, (int) (short) 10, 0L, 52, (int) (byte) -1);
        int int24 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, 11, 4, (int) '4', 0);
        int int29 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) '1', (int) 'd', (int) (short) -1, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) '2', byteArray6, 54, 13);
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
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 4 + "'", int24 == 4);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 100 + "'", int29 == 100);
    }

    @Test
    public void test08522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08522");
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
        // The following exception was thrown during execution in test generation
        try {
            long long46 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray34, (int) '3', 98L, 13, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 51 out of bounds for length 6");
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
    }

    @Test
    public void test08523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08523");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 8, booleanArray8, 54, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '0' + "'", char25 == '0');
    }

    @Test
    public void test08524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08524");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 23, (int) 'c', "0", 12, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08525");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("0", 0, 12, (int) '5', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08526");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(1553L, (int) (byte) 100, "h0000000000", (int) '2', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08527");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray9, 0, (long) (byte) 10, 11, (int) '2');
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'd', (int) '0', byteArray9, (int) (short) 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, 48, byteArray17, (-16), (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
    public void test08528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08528");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        long long12 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) (short) 100, (long) 4, 97, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 4L + "'", long12 == 4L);
    }

    @Test
    public void test08529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08529");
        java.util.UUID uUID0 = null;
        byte[] byteArray17 = new byte[] { (byte) 10, (byte) 0 };
        int int22 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray17, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray17, 0, (int) (short) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray25, (int) '2', 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray25, (int) 'a', (int) (byte) 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray31, 13, (int) (short) -1);
        int int39 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray31, 0, (int) ' ', 97, 0);
        byte[] byteArray42 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray31, 97, (-1));
        byte[] byteArray45 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray42, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray48 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', 5, byteArray42, 2, 0);
        short short53 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray48, 5, (short) 0, 11, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray56 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray48, 13, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 32 + "'", int39 == 32);
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + short53 + "' != '" + (short) 0 + "'", short53 == (short) 0);
    }

    @Test
    public void test08530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08530");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        int int17 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) (short) 100, (int) (short) 1, 4, (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            int int23 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 100, 52, (int) (byte) -16, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 4");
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
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'd' + "'", char18 == 'd');
    }

    @Test
    public void test08531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08531");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(98, 54, "23000000000", 257, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08532");
        java.util.UUID uUID0 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray21, (int) 'b', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.intToByteArray(1, 4, byteArray27, (int) (byte) 0, 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 1, (int) (short) 1, byteArray27, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray27, 8, 23);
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
    public void test08533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08533");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) (short) -1, booleanArray10, (int) '1', (-1));
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 10, 50, booleanArray10, 23, 52);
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
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
    }

    @Test
    public void test08534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08534");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID3 = null;
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID3, byteArray6, (int) '1', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray6, (int) '2', 0);
        short short27 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray22, (int) '8', (short) (byte) 1, (int) '5', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray22, 0, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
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
        org.junit.Assert.assertTrue("'" + short27 + "' != '" + (short) 1 + "'", short27 == (short) 1);
    }

    @Test
    public void test08535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08535");
        int[] intArray9 = new int[] { '5' };
        int[] intArray12 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray9, (-1), (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) '4', (int) '#', intArray9, (int) (short) -1, (int) (short) 0);
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, 4, (long) (-1), 8, (int) (byte) -1);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray(0L, (int) '0', intArray15, (int) '8', (int) (byte) 0);
        int[] intArray26 = org.apache.commons.lang3.Conversion.longToIntArray((long) 52, (int) 'b', intArray23, 0, (int) (short) 0);
        long long31 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray26, (int) ' ', 52L, (int) '2', (-1));
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray12);
        org.junit.Assert.assertArrayEquals(intArray12, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 53 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + (-1L) + "'", long20 == (-1L));
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray26);
        org.junit.Assert.assertArrayEquals(intArray26, new int[] { 53 });
        org.junit.Assert.assertTrue("'" + long31 + "' != '" + 52L + "'", long31 == 52L);
    }

    @Test
    public void test08536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08536");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, (int) (byte) 1, "300001", (int) 'c', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08537");
        short[] shortArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray5 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) -1, 99, shortArray2, 3, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08538");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
    }

    @Test
    public void test08539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08539");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('1');
        long long10 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray5, 32, (long) 35, 32, (int) (short) 0);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.longToBinary((long) 53, 35, booleanArray5, 52, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 13, booleanArray5, (int) (short) 100, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, false, false });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 35L + "'", long10 == 35L);
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + '8' + "'", char11 == '8');
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, false, false });
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '8' + "'", char15 == '8');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '1' + "'", char16 == '1');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '8' + "'", char17 == '8');
    }

    @Test
    public void test08540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08540");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray0, 99, (int) 'c', (int) '5', (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08541");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 11, (byte) 10, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + byte12 + "' != '" + (byte) 10 + "'", byte12 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '4' + "'", char13 == '4');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
    }

    @Test
    public void test08542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08542");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray5, 1, (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '2' + "'", char13 == '2');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
    }

    @Test
    public void test08543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08543");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 0, 3, "", (-1), (int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08544");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, 99, booleanArray2, 6, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08545");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("3", (int) (short) 257, (short) 23, (int) (byte) 23, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08546");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) 'b', 0L, 0, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) (byte) 1, byteArray7, 2, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID22 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray7, (int) 'b');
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
    public void test08547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08547");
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
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray32, 98, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test08548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08548");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray2, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID17 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray2, (int) (short) 1);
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
    }

    @Test
    public void test08549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08549");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, 10487362, "", 12, 54);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08550");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("00000000000000", 5, (short) (byte) 23, 98, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08551");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] {};
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short19 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray9, 52, (int) (byte) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) ' ', (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, 97, byteArray25, (int) '5', 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray(97, (int) '#', byteArray25, (int) '#', (int) (short) 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', 50, byteArray31, 6, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID36 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray34, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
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
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
    }

    @Test
    public void test08552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08552");
        short[] shortArray18 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray18, (int) ' ', (int) (byte) 0);
        long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray18, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray29 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray18, 48, 0);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.intToShortArray(32, 4, shortArray18, (int) (short) 100, (int) (short) 0);
        short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray(13, 32, shortArray18, 53, (int) (short) 0);
        short[] shortArray38 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', (int) 'd', shortArray35, 52, (int) (byte) -16);
        short[] shortArray41 = org.apache.commons.lang3.Conversion.longToShortArray(48L, 11, shortArray35, 11, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int46 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray41, (int) (short) 257, (int) (byte) -16, (int) 'a', 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 10L + "'", long26 == 10L);
        org.junit.Assert.assertNotNull(shortArray29);
        org.junit.Assert.assertArrayEquals(shortArray29, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray32);
        org.junit.Assert.assertArrayEquals(shortArray32, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray38);
        org.junit.Assert.assertArrayEquals(shortArray38, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray41);
        org.junit.Assert.assertArrayEquals(shortArray41, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test08553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08553");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 5);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray10, 98, (int) (byte) 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25, 0);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, 3, booleanArray25, (int) (short) 0, (int) (byte) 1);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray25);
        java.lang.Class<?> wildcardClass32 = booleanArray25.getClass();
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '0' + "'", char17 == '0');
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 100L + "'", long22 == 100L);
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '0' + "'", char27 == '0');
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + 'c' + "'", char31 == 'c');
        org.junit.Assert.assertNotNull(wildcardClass32);
    }

    @Test
    public void test08554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08554");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray10, (int) '1', 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 13, 4, booleanArray10, 0, (int) (byte) -1);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32, 2);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32);
        // The following exception was thrown during execution in test generation
        try {
            char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -13 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '4' + "'", char35 == '4');
    }

    @Test
    public void test08555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08555");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('3');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, true, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'c' + "'", char2 == 'c');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '3' + "'", char3 == '3');
    }

    @Test
    public void test08556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08556");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) '4', (-1), booleanArray12, (int) (short) 1, 0);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        long long37 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, 2, (long) '4', (int) ' ', 2);
        boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) '6', booleanArray12, (-1), 0);
        char char42 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray40, 2);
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
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '2' + "'", char32 == '2');
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 52L + "'", long37 == 52L);
        org.junit.Assert.assertNotNull(booleanArray40);
        assertBooleanArrayEquals(booleanArray40, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char42 + "' != '" + '0' + "'", char42 == '0');
    }

    @Test
    public void test08557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08557");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) '8', (short) 1, (int) '4', 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, (int) (byte) 1);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', (long) 98, 49, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3, (int) 'a');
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
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 98L + "'", long22 == 98L);
    }

    @Test
    public void test08558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08558");
        int[] intArray2 = null;
        int[] intArray5 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 0, 2, intArray2, 98, (int) (byte) 0);
        org.junit.Assert.assertNull(intArray5);
    }

    @Test
    public void test08559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08559");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -16, (int) '8', "23000000000", 13, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "23000000000" + "'", str5, "23000000000");
    }

    @Test
    public void test08560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08560");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray10, (int) '1', 0);
        long long30 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) (byte) 0, (long) '1', 5, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', 0, booleanArray10, 6, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + long30 + "' != '" + 17L + "'", long30 == 17L);
    }

    @Test
    public void test08561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08561");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            int int33 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, 97, (int) '#', (int) '3', 10487362);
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
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '0' + "'", char23 == '0');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '4' + "'", char26 == '4');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '8' + "'", char28 == '8');
    }

    @Test
    public void test08562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08562");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.longToBinary(50L, (int) 'c', booleanArray10, 35, 97);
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
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '4' + "'", char32 == '4');
    }

    @Test
    public void test08563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08563");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 1, 32, shortArray15, 13, 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray(0L, 0, shortArray15, 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, 50, 98, 99, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test08564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08564");
        short[] shortArray7 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long12 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 52, (long) (short) 1, 11, (int) (short) -1);
        long long17 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 99, 6L, 5, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) -1, (int) '2', shortArray7, (int) (byte) 0, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 1L + "'", long12 == 1L);
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 6L + "'", long17 == 6L);
    }

    @Test
    public void test08565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08565");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        long long20 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray8, 98, (int) (byte) 0);
        short short28 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, 0, (short) (byte) 1, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short33 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, 6, (short) (byte) 1, (int) '2', 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '0' + "'", char15 == '0');
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 100L + "'", long20 == 100L);
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + short28 + "' != '" + (short) 1 + "'", short28 == (short) 1);
    }

    @Test
    public void test08566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08566");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("hi!", 23, 1, (int) (short) -1, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08567");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray(11, (int) (byte) 10, shortArray14, 1, (int) (byte) 0);
        long long38 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray33, 0, (long) 48, (int) '5', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.intToShortArray((int) '#', 13, shortArray33, 53, 4);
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
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 48L + "'", long38 == 48L);
    }

    @Test
    public void test08568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08568");
        boolean[] booleanArray4 = new boolean[] { true, false, true, true };
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray4);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray4);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray4);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray4);
        // The following exception was thrown during execution in test generation
        try {
            char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray4, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 100 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'd' + "'", char5 == 'd');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'd' + "'", char6 == 'd');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'b' + "'", char7 == 'b');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
    }

    @Test
    public void test08569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08569");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray31, 1);
        boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.longToBinary(1553L, (int) (byte) 23, booleanArray31, (int) (short) 0, (-16));
        // The following exception was thrown during execution in test generation
        try {
            char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray31, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=32");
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
        org.junit.Assert.assertNotNull(booleanArray39);
        assertBooleanArrayEquals(booleanArray39, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08570");
        int[] intArray15 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray15, 11, (int) (byte) 0);
        int[] intArray26 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray15, 100, 0);
        int[] intArray29 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, 50, intArray26, (int) (byte) -1, (int) (byte) -1);
        long long34 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray26, (int) (short) 0, 0L, (int) '0', (-1));
        int[] intArray37 = org.apache.commons.lang3.Conversion.longToIntArray(1L, 0, intArray26, (int) '5', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray40 = org.apache.commons.lang3.Conversion.longToIntArray((long) 50, 10487362, intArray37, (-16), (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 0L + "'", long20 == 0L);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray26);
        org.junit.Assert.assertArrayEquals(intArray26, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray29);
        org.junit.Assert.assertArrayEquals(intArray29, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 0L + "'", long34 == 0L);
        org.junit.Assert.assertNotNull(intArray37);
        org.junit.Assert.assertArrayEquals(intArray37, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test08571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08571");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 32, booleanArray8, 98, (int) (short) 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            int int30 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, 1, (int) '0', (int) ' ', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
    }

    @Test
    public void test08572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08572");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray((int) '#', (int) 'd', shortArray12, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, (int) (byte) -1, shortArray12, 1, (int) (byte) 100);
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
    public void test08573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08573");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 51, booleanArray3, 1, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
    }

    @Test
    public void test08574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08574");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray3, 0, 0);
        short short18 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray13, 32, (short) (byte) 100, 10487362, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte23 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray13, (int) '8', (byte) 10, (int) ' ', 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + short18 + "' != '" + (short) 100 + "'", short18 == (short) 100);
    }

    @Test
    public void test08575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08575");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        long long21 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, (int) (short) 10, 0L, 52, (int) (byte) -1);
        int int26 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, 11, 4, (int) '4', 0);
        int int31 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) '1', (int) 'd', (int) (short) -1, 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) (short) 1, byteArray8, 48, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 23, 6, byteArray34, 50, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long21 + "' != '" + 0L + "'", long21 == 0L);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 4 + "'", int26 == 4);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 100 + "'", int31 == 100);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08576");
        byte[] byteArray2 = new byte[] {};
        byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray2, (int) (short) -1, (int) (byte) 0);
        long long10 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, 0, (long) (byte) 10, 11, (int) '2');
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) 100, (int) (byte) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID17 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray5, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) 100 + "'", short15 == (short) 100);
    }

    @Test
    public void test08577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08577");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray17, (int) '1', (int) (byte) -1);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray(49, 99, shortArray17, (int) (short) 100, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.intToShortArray(4, (-16), shortArray23, (int) '6', 35);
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
    public void test08578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08578");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.intToByteArray((int) '8', (int) (short) 100, byteArray7, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray15, (-1), (int) 'c', (int) (byte) 23, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 100L + "'", long12 == 100L);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
    }

    @Test
    public void test08579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08579");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray8, (int) '1', 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            long long29 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, 0, 0L, 0, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
    }

    @Test
    public void test08580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08580");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 1, 32, shortArray17, 13, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray(0L, 0, shortArray17, 1, 0);
        long long28 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray17, 1, (long) (short) 1, 13, 4);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 4, shortArray17, 10, 52);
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + (-536788991L) + "'", long28 == (-536788991L));
    }

    @Test
    public void test08581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08581");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        int int16 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 0, (int) 'b', 4, 2);
        // The following exception was thrown during execution in test generation
        try {
            int int21 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, (int) (byte) -1, (int) ' ', 5, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10487362 + "'", int16 == 10487362);
    }

    @Test
    public void test08582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08582");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray15, (int) '1', (int) (byte) -1);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'b', 54, shortArray15, (int) (short) 100, (int) (short) -1);
        java.lang.Class<?> wildcardClass22 = shortArray15.getClass();
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test08583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08583");
        boolean[] booleanArray20 = new boolean[] { false, true, false, false, false, false };
        byte byte25 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray20, 1, (byte) 1, 5, 0);
        int int30 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray20, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray20);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray20, (int) '1', 0);
        boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray20, 52, (int) (byte) -1);
        boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray37, (int) (short) 100, 0);
        char char41 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray40);
        char char42 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray40);
        char char43 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray40);
        boolean[] booleanArray46 = org.apache.commons.lang3.Conversion.longToBinary((long) '0', (int) '5', booleanArray40, 1, (int) (byte) 0);
        boolean[] booleanArray49 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 53, booleanArray40, 0, (int) (byte) 0);
        boolean[] booleanArray52 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, (int) (byte) 100, booleanArray49, (int) (short) 100, 0);
        byte byte57 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray52, 100, (byte) 0, (int) (short) -16, (int) (short) 0);
        char char58 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray52);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray61 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, (int) (short) 10, booleanArray52, (int) (short) 23, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray20);
        assertBooleanArrayEquals(booleanArray20, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte25 + "' != '" + (byte) 1 + "'", byte25 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 52 + "'", int30 == 52);
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray37);
        assertBooleanArrayEquals(booleanArray37, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray40);
        assertBooleanArrayEquals(booleanArray40, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '0' + "'", char41 == '0');
        org.junit.Assert.assertTrue("'" + char42 + "' != '" + '4' + "'", char42 == '4');
        org.junit.Assert.assertTrue("'" + char43 + "' != '" + '2' + "'", char43 == '2');
        org.junit.Assert.assertNotNull(booleanArray46);
        assertBooleanArrayEquals(booleanArray46, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray49);
        assertBooleanArrayEquals(booleanArray49, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray52);
        assertBooleanArrayEquals(booleanArray52, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte57 + "' != '" + (byte) 0 + "'", byte57 == (byte) 0);
        org.junit.Assert.assertTrue("'" + char58 + "' != '" + '2' + "'", char58 == '2');
    }

    @Test
    public void test08584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08584");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) 50, (int) '4', shortArray10, (int) '0', (int) (short) 0);
        long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 257, (long) (byte) -16, 5, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long31 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 98, (long) (short) 10, 50, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 1L + "'", long18 == 1L);
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + (-16L) + "'", long26 == (-16L));
    }

    @Test
    public void test08585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08585");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, 3, "hi!", 1, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08586");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("ff", (int) (byte) -1, 51, (int) (short) 257, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08587");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) '8', (short) 1, (int) '4', 0);
        java.lang.Class<?> wildcardClass13 = booleanArray3.getClass();
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 1 + "'", short12 == (short) 1);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test08588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08588");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, (int) 'a', booleanArray8, (int) (short) 100, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short25 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, 11, (short) 10, (int) (byte) -16, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 11 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '0' + "'", char15 == '0');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '0' + "'", char16 == '0');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '4' + "'", char17 == '4');
        org.junit.Assert.assertNotNull(booleanArray20);
        assertBooleanArrayEquals(booleanArray20, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08589");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray16, 48, 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.intToShortArray(32, 4, shortArray16, (int) (short) 100, (int) (short) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray(97L, 32, shortArray30, (int) (byte) 100, (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray((-16L), 2, shortArray33, 48, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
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
    public void test08590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08590");
        short[] shortArray18 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray18, (int) ' ', (int) (byte) 0);
        long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray18, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray29 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray18, 48, 0);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.intToShortArray(32, 4, shortArray18, (int) (short) 100, (int) (short) 0);
        short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray(13, 32, shortArray18, 53, (int) (short) 0);
        short[] shortArray38 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', (int) 'd', shortArray35, 52, (int) (byte) -16);
        short[] shortArray41 = org.apache.commons.lang3.Conversion.longToShortArray(48L, 11, shortArray35, 11, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int46 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray41, (int) (short) -1, (int) (byte) 10, (int) (short) 23, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 10L + "'", long26 == 10L);
        org.junit.Assert.assertNotNull(shortArray29);
        org.junit.Assert.assertArrayEquals(shortArray29, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray32);
        org.junit.Assert.assertArrayEquals(shortArray32, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray38);
        org.junit.Assert.assertArrayEquals(shortArray38, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray41);
        org.junit.Assert.assertArrayEquals(shortArray41, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test08591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08591");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("ff", 5, 100, 11, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08592");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('a');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, (int) '1', booleanArray3, (int) '#', (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, true });
    }

    @Test
    public void test08593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08593");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray16, 48, 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.intToShortArray(32, 4, shortArray16, (int) (short) 100, (int) (short) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray(13, 32, shortArray16, 53, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'b', 1, shortArray33, 0, 13);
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
    public void test08594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08594");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("ff", (int) (byte) 100, (short) 0, (int) (byte) -1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08595");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray5, (int) (byte) 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray(11L, 100, intArray5, 10487362, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 100 });
    }

    @Test
    public void test08596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08596");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) (short) -1, (-1), (int) (byte) -1, (-1));
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray(97, 100, shortArray12, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) 'c', 52, 99, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(shortArray20);
        org.junit.Assert.assertArrayEquals(shortArray20, new short[] {});
    }

    @Test
    public void test08597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08597");
        int[] intArray13 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray13, 11, (int) (byte) 0);
        int[] intArray24 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray13, 100, 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (-1), (int) (byte) 10, intArray24, 2, (int) (byte) -16);
        int[] intArray30 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 100, 13, intArray27, (int) '5', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long35 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray27, 52, (long) '4', 1, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(intArray30);
        org.junit.Assert.assertArrayEquals(intArray30, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test08598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08598");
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
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray30);
        // The following exception was thrown during execution in test generation
        try {
            char char39 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray30, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 56 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '4' + "'", char37 == '4');
    }

    @Test
    public void test08599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08599");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('4');
        byte byte6 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, 10487362, (byte) -16, 8, (int) (byte) -1);
        char char7 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 35 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, true, false });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) -16 + "'", byte6 == (byte) -16);
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + '2' + "'", char7 == '2');
    }

    @Test
    public void test08600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08600");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 8, byteArray8, 50, (int) (byte) -1);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray((long) 100, 10, byteArray8, 100, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 10, byteArray27, 50, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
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
    }

    @Test
    public void test08601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08601");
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
            short short36 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) '1', (short) 10, 0, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test08602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08602");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("c", 56, (byte) 23, (int) 'c', (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08603");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray7, 0, 2);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID28 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray7, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test08604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08604");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 0);
        byte byte35 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, (int) (byte) 0, (byte) 100, 0, (int) (short) 1);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        java.lang.Class<?> wildcardClass37 = booleanArray10.getClass();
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
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertTrue("'" + byte35 + "' != '" + (byte) 100 + "'", byte35 == (byte) 100);
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
        org.junit.Assert.assertNotNull(wildcardClass37);
    }

    @Test
    public void test08605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08605");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray17, (int) '1', (int) (byte) -1);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray20, (int) (short) 1, (-1));
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray(50L, 10, shortArray28, 0, (int) (short) -1);
        int int36 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray31, 99, 100, 99, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            int int41 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray31, (int) (short) 10, (int) 'b', (int) (short) -16, (int) ' ');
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
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 100 + "'", int36 == 100);
    }

    @Test
    public void test08606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08606");
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray9, (int) (byte) 100, 0);
        boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray9, 10, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray16);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray16);
        boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) '2', booleanArray16, (int) '5', 0);
        byte byte26 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray21, (int) (byte) 1, (byte) -16, (-1), 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, (int) '5', booleanArray21, (int) (byte) -1, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray16);
        assertBooleanArrayEquals(booleanArray16, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'b' + "'", char17 == 'b');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'd' + "'", char18 == 'd');
        org.junit.Assert.assertNotNull(booleanArray21);
        assertBooleanArrayEquals(booleanArray21, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + byte26 + "' != '" + (byte) -16 + "'", byte26 == (byte) -16);
    }

    @Test
    public void test08607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08607");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray16, (int) (short) 1, (int) (short) -1);
        int int32 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray16, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        int int37 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray16, 50, (int) '#', 53, (int) (short) -1);
        short[] shortArray40 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, (int) '1', shortArray16, (int) '4', 0);
        short[] shortArray43 = org.apache.commons.lang3.Conversion.intToShortArray(50, 52, shortArray40, 8, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray46 = org.apache.commons.lang3.Conversion.longToShortArray((long) (short) 100, (int) (byte) 0, shortArray43, 0, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 1 + "'", int32 == 1);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 35 + "'", int37 == 35);
        org.junit.Assert.assertNotNull(shortArray40);
        org.junit.Assert.assertArrayEquals(shortArray40, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray43);
        org.junit.Assert.assertArrayEquals(shortArray43, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test08608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08608");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray19, (int) '1', (int) (byte) -1);
        int int27 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray22, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray22, (int) (short) 1, (-1));
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray22, (int) (byte) 1, (int) (short) -1);
        short[] shortArray36 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 0, 0, shortArray22, (int) (short) 0, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray22, (int) (short) 0, (long) 'd', (int) (short) 1, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(shortArray36);
        org.junit.Assert.assertArrayEquals(shortArray36, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test08609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08609");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 3, 97, "h0000000000", (int) '4', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08610");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray7, (-1), (int) (short) 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray7, 1, (int) (byte) 0);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (byte) 10, booleanArray7, (int) (short) 0, 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray17);
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '2' + "'", char8 == '2');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
    }

    @Test
    public void test08611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08611");
        int[] intArray7 = new int[] { '5' };
        int[] intArray10 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray7, (-1), (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) '4', (int) '#', intArray7, (int) (short) -1, (int) (short) 0);
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 4, (long) (-1), 8, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -16, (int) '2', intArray13, 13, 23);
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
    }

    @Test
    public void test08612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08612");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray26, (int) ' ', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) '1', 35, byteArray29, (int) '5', 0);
        short short37 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray29, (int) 'a', (short) (byte) 0, 3, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short42 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray29, 2, (short) (byte) -16, (int) (short) 1, 49);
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
        org.junit.Assert.assertTrue("'" + short37 + "' != '" + (short) 0 + "'", short37 == (short) 0);
    }

    @Test
    public void test08613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08613");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.intToBinary((int) '1', 2, booleanArray10, (int) (short) 1, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, false, false, true, true, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, false, false, true, true, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '0' + "'", char25 == '0');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
    }

    @Test
    public void test08614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08614");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, (int) (byte) 23, "00000000000000", 49, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08615");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray10, 0, (int) (short) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray30);
        // The following exception was thrown during execution in test generation
        try {
            int int36 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray30, (int) '6', (-1), (-1), 23);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 54 out of bounds for length 6");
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
    public void test08616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08616");
        short[] shortArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray5 = org.apache.commons.lang3.Conversion.longToShortArray(99L, (int) (byte) -16, shortArray2, (int) '0', (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08617");
        java.util.UUID uUID2 = null;
        byte[] byteArray15 = new byte[] { (byte) 10, (byte) 0 };
        int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray15, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray15, 0, (int) (short) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray23, (int) '2', 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray23, (int) 'a', (int) (byte) 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray29, 13, (int) (short) -1);
        long long37 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray32, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        byte[] byteArray40 = org.apache.commons.lang3.Conversion.longToByteArray(32L, 0, byteArray32, 11, 0);
        byte[] byteArray43 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray40, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray46 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) 'c', byteArray40, (int) 'd', (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 100L + "'", long37 == 100L);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08618");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '2', 98, "8c004100000", 51, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08619");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(0, 23, "230000000000", 54, (int) (short) 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "230000000000" + "'", str5, "230000000000");
    }

    @Test
    public void test08620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08620");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 98 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '0' + "'", char23 == '0');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '4' + "'", char26 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '0' + "'", char27 == '0');
    }

    @Test
    public void test08621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08621");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("ff", 49, (-1), 97, (int) (byte) -16);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test08622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08622");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        long long13 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray7, (int) 'd', 100L, 0, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray7, 0, 0);
        short short22 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray17, 32, (short) (byte) 100, 10487362, (int) (byte) 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray17);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray17);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray17);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.longToBinary((long) 'c', 0, booleanArray17, 2, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 23, (int) '4', booleanArray17, 50, (int) (short) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 100L + "'", long13 == 100L);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + 'b' + "'", char14 == 'b');
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + short22 + "' != '" + (short) 100 + "'", short22 == (short) 100);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + 'b' + "'", char23 == 'b');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + 'b' + "'", char24 == 'b');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + 'b' + "'", char25 == 'b');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { true, false, true, true });
    }

    @Test
    public void test08623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08623");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray8, 10, (int) (short) -1);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray11, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=56");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'a' + "'", char12 == 'a');
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'a' + "'", char13 == 'a');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '5' + "'", char15 == '5');
    }

    @Test
    public void test08624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08624");
        int[] intArray13 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray13, 11, (int) (byte) 0);
        int[] intArray24 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray13, 100, 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', 52, intArray13, 10487362, 0);
        long long32 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 0, (long) '1', 4, (int) (byte) 1);
        int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) 3, (int) (byte) 1, intArray13, (int) '5', (int) (short) -1);
        long long40 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 8, (long) (byte) 0, (int) '3', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long45 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) '6', 1L, (int) (short) -16, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(intArray35);
        org.junit.Assert.assertArrayEquals(intArray35, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long40 + "' != '" + 0L + "'", long40 == 0L);
    }

    @Test
    public void test08625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08625");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.longToBinary((long) '4', (-1), booleanArray14, (int) (short) 1, 0);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        long long39 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray14, 2, (long) '4', (int) ' ', 2);
        boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) '6', booleanArray14, (-1), 0);
        char char43 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray42);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray46 = org.apache.commons.lang3.Conversion.intToBinary(4, 48, booleanArray42, 53, (int) (byte) 23);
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
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '2' + "'", char34 == '2');
        org.junit.Assert.assertTrue("'" + long39 + "' != '" + 52L + "'", long39 == 52L);
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char43 + "' != '" + '4' + "'", char43 == '4');
    }

    @Test
    public void test08626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08626");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('a');
        // The following exception was thrown during execution in test generation
        try {
            long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 2, (-536788991L), 54, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, true });
    }

    @Test
    public void test08627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08627");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        long long23 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 1, (long) (byte) -16, 53, 0);
        long long28 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 10, (long) 10487362, (int) (short) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 100, 51, shortArray10, (int) (short) 23, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 1L + "'", long18 == 1L);
        org.junit.Assert.assertTrue("'" + long23 + "' != '" + (-16L) + "'", long23 == (-16L));
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 10487362L + "'", long28 == 10487362L);
    }

    @Test
    public void test08628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08628");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, (int) (short) 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray12, (int) '1', 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.longToBinary((long) 32, 0, booleanArray12, 2, 2);
        char char35 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char36 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -16, 11, booleanArray12, (int) '6', 8);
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
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '4' + "'", char37 == '4');
    }

    @Test
    public void test08629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08629");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int28 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) (byte) 0, (int) (short) 100, (int) (short) 257, 2);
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
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
    }

    @Test
    public void test08630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08630");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        long long26 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, 52, 54307L, (int) '8', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            short short34 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, (int) (byte) -1, (short) -1, 257, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
    }

    @Test
    public void test08631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08631");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, 257, "c", 35, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08632");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) '4', (-1), booleanArray12, (int) (short) 1, 0);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.longToBinary((long) '1', 0, booleanArray12, 13, (int) (short) 0);
        char char36 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray35);
        // The following exception was thrown during execution in test generation
        try {
            char char38 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray35, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: -1 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '2' + "'", char32 == '2');
        org.junit.Assert.assertNotNull(booleanArray35);
        assertBooleanArrayEquals(booleanArray35, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
    }

    @Test
    public void test08633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08633");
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
        long long42 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) 'c', (long) '0', (int) (byte) 1, 0);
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
        org.junit.Assert.assertTrue("'" + long42 + "' != '" + 48L + "'", long42 == 48L);
    }

    @Test
    public void test08634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08634");
        java.util.UUID uUID2 = null;
        byte[] byteArray3 = new byte[] {};
        short short8 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, 0, 2, (int) ' ', 52);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray3, 4, 0);
        short short21 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (byte) 0, (short) 1, (int) 'a', (int) 'b');
        short short26 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, 4, (short) 100, (int) 'a', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray((long) 0, 12, byteArray3, 35, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + short26 + "' != '" + (short) 100 + "'", short26 == (short) 100);
    }

    @Test
    public void test08635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08635");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        long long17 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) (byte) 1, 54L, (-1), (int) (short) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte25 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 0, (byte) -1, (int) ' ', (int) (byte) 1);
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
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 54L + "'", long17 == 54L);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'd' + "'", char18 == 'd');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'b' + "'", char20 == 'b');
    }

    @Test
    public void test08636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08636");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray19, 0, (int) (short) 0);
        int int27 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray19, 0, (int) (short) 100, 52, 5);
        long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray19, 0, (long) 53, 1, (int) (short) -1);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.intToByteArray(0, 5, byteArray19, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long40 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray19, (int) (byte) 23, (long) (short) -16, 10, 12);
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
    }

    @Test
    public void test08637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08637");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((int) '#', (int) 'd', shortArray10, 48, 0);
        java.lang.Class<?> wildcardClass22 = shortArray21.getClass();
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 10L + "'", long18 == 10L);
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test08638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08638");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(54, (int) (byte) -16, "ff", 12, (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08639");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray10, (int) 'b', (int) (byte) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 5);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 97, booleanArray10, 12, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long33 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray28, (int) (byte) -1, (long) '1', 10487362, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '8' + "'", char24 == '8');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08640");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        int int22 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, 0, (int) 'b', 4, 2);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) 0, 35, shortArray14, 50, (int) (byte) 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(24L, 13, shortArray25, 99, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) '5', 54, shortArray25, 8, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 10487362 + "'", int22 == 10487362);
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test08641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08641");
        int[] intArray13 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray13, 11, (int) (byte) 0);
        int[] intArray24 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray13, 100, 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', 52, intArray13, 10487362, 0);
        long long32 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 0, (long) '1', 4, (int) (byte) 1);
        int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) 3, (int) (byte) 1, intArray13, (int) '5', (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long40 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray35, (int) (short) 100, (long) (short) 10, 4, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(intArray35);
        org.junit.Assert.assertArrayEquals(intArray35, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test08642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08642");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("", (int) (short) -16, 54L, 4, 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 54L + "'", long5 == 54L);
    }

    @Test
    public void test08643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08643");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 32, booleanArray10, 98, (int) (short) 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray26);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -1, 8, booleanArray26, (int) (byte) 0, (int) (byte) 1);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray30);
        // The following exception was thrown during execution in test generation
        try {
            char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray30, (int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=51");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + 'c' + "'", char31 == 'c');
    }

    @Test
    public void test08644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08644");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray18, (int) 'a', (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray24, (int) ' ', 0);
        long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray24, (int) (byte) 1, 56L, (int) (byte) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID34 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray24, 257);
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
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 56L + "'", long32 == 56L);
    }

    @Test
    public void test08645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08645");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (byte) 1, booleanArray5, 5, (-1));
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray9);
        int int15 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray9, 50, 8, (int) (byte) 1, 0);
        long long20 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray9, (int) 'a', 11L, 5, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary((long) 49, (int) (byte) -1, booleanArray9, (int) (byte) 0, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'd' + "'", char10 == 'd');
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 8 + "'", int15 == 8);
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 11L + "'", long20 == 11L);
    }

    @Test
    public void test08646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08646");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.longToBinary((long) 5, (int) '6', booleanArray7, 0, (int) (short) 1);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) '2', booleanArray7, 11, 0);
        boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.longToBinary((long) '#', 4, booleanArray18, (int) (short) -1, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray21);
        // The following exception was thrown during execution in test generation
        try {
            char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray21, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=8");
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
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + 'a' + "'", char22 == 'a');
    }

    @Test
    public void test08647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08647");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        char char32 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        char char34 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        char char35 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        byte byte41 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, (int) 'b', (byte) -16, 100, 0);
        boolean[] booleanArray44 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 1, (int) '1', booleanArray14, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray47 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) (byte) -16, booleanArray14, (int) (short) 10, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 6");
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
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '0' + "'", char32 == '0');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
        org.junit.Assert.assertTrue("'" + byte41 + "' != '" + (byte) -16 + "'", byte41 == (byte) -16);
        org.junit.Assert.assertNotNull(booleanArray44);
        assertBooleanArrayEquals(booleanArray44, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08648");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray5, 1, (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            int int19 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) (byte) 1, (int) '#', 10487362, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '2' + "'", char13 == '2');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '2' + "'", char14 == '2');
    }

    @Test
    public void test08649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08649");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray26, (int) ' ', 0);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray26, (int) (byte) 1, 56L, (int) (byte) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray((long) (short) -1, 257, byteArray26, (int) '3', 51);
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
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 56L + "'", long34 == 56L);
    }

    @Test
    public void test08650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08650");
        int[] intArray9 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        long long19 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) '0', (long) 100, (int) '0', 0);
        long long24 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, 52, 97L, (int) 'd', (-1));
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, (int) 'b', intArray9, (int) (short) -1, (int) (short) -1);
        int[] intArray30 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 257, 3, intArray9, (int) (short) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long35 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray30, (int) (short) -16, 1L, 99, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(intArray30);
        org.junit.Assert.assertArrayEquals(intArray30, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test08651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08651");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 257, 51, "h5000000000000000000", (int) '#', (int) (short) -16);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h5000000000000000000" + "'", str5, "h5000000000000000000");
    }

    @Test
    public void test08652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08652");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray9, 11, (byte) 10, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        int int23 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray9, 99, (int) '2', 8, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.longToBinary(2L, 4, booleanArray9, (int) '0', (int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 48 out of bounds for length 4");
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
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 50 + "'", int23 == 50);
    }

    @Test
    public void test08653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08653");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("8c004100000", (int) (byte) 0, (short) 23, 4, 0);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 23 + "'", short5 == (short) 23);
    }

    @Test
    public void test08654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08654");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("300001", 1, (short) (byte) -16, 11, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08655");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("230000000000", 56, 12, (int) '2', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08656");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray5, 1, (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            byte byte20 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, (-16), (byte) -1, 1, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -16 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '2' + "'", char13 == '2');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
    }

    @Test
    public void test08657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08657");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('a');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, (int) '5', booleanArray3, (int) '5', (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'a' + "'", char4 == 'a');
    }

    @Test
    public void test08658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08658");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, (int) (short) 100, (long) '#', (int) (byte) -1, (int) (short) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 10, 11, byteArray6, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 23, (int) '1', byteArray6, 8, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 35L + "'", long16 == 35L);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08659");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("8c004100000", 0, (byte) 100, 2, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08660");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=99");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
    }

    @Test
    public void test08661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08661");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 1, 53, "00000000000", 35, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08662");
        java.util.UUID uUID0 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray9, 0, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray17, (int) '2', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray17, (int) 'b', 0);
        long long28 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray23, (int) (byte) 0, (long) 1, (int) '2', (int) (short) -1);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray23, (int) 'b', (int) (byte) 0);
        int int36 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray31, 6, (int) (short) 257, (int) (byte) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int41 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray31, (int) '0', (int) (short) 10, 52, 51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 257 + "'", int36 == 257);
    }

    @Test
    public void test08663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08663");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray3, 97, 0);
        long long11 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) (byte) 0, 97L, (int) '8', (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 2);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 13, 0, 49, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int23 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 53, 50, (int) (byte) 1, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 53 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 97L + "'", long11 == 97L);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '2' + "'", char13 == '2');
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test08664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08664");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, (int) (byte) 10, "h2300000000000d0000000", (int) (byte) 23, (int) (short) -16);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h2300000000000d0000000" + "'", str5, "h2300000000000d0000000");
    }

    @Test
    public void test08665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08665");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) -16, 50, "300001", (int) (short) 1, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08666");
        int[] intArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray0, 35, (long) (byte) -16, 2, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08667");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray22);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray22);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray22);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray22);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray22);
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '4' + "'", char26 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
    }

    @Test
    public void test08668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08668");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("0", (int) (byte) 23, (int) (byte) -16, 52, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08669");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(11, (int) '4', booleanArray5, 48, (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        java.lang.Class<?> wildcardClass14 = booleanArray5.getClass();
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'd' + "'", char13 == 'd');
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test08670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08670");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray7, 10, 0);
        long long19 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray14, (int) (byte) 1, 54L, (-1), (int) (short) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 1, (int) 'c', booleanArray14, (int) (byte) -16, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long19 + "' != '" + 54L + "'", long19 == 54L);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'd' + "'", char20 == 'd');
    }

    @Test
    public void test08671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08671");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = new byte[] {};
        short short6 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray1, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray1, 0, 2, (int) ' ', 52);
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray1, (int) (byte) -1, (short) 100, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, (int) (byte) 10, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
        org.junit.Assert.assertTrue("'" + short16 + "' != '" + (short) 100 + "'", short16 == (short) 100);
    }

    @Test
    public void test08672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08672");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char5 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, (int) (byte) 0);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'd' + "'", char2 == 'd');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + 'b' + "'", char3 == 'b');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'd' + "'", char5 == 'd');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'd' + "'", char6 == 'd');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'b' + "'", char7 == 'b');
    }

    @Test
    public void test08673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08673");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, 99, "h5000000000", (int) 'b', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08674");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray7, 0, (int) (short) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.intToByteArray(50, (-1), byteArray15, 98, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray15, (int) ' ', 6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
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
    public void test08675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08675");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray6, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID19 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray6, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
    public void test08676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08676");
        short[] shortArray14 = new short[] {};
        int int19 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray14, (int) (short) 1, (int) (byte) 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray22, (int) (short) 100, 0);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray25, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray25, 1, (int) (byte) 0);
        short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray33, (int) '0', (int) (short) -1);
        long long41 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray33, (int) '0', 53L, 48, (int) (byte) -1);
        short[] shortArray44 = org.apache.commons.lang3.Conversion.intToShortArray(5, (int) (short) 100, shortArray33, (int) '1', (int) (short) 0);
        int int49 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray44, (int) (byte) 1, (int) 'a', (int) '0', (int) (byte) -16);
        short[] shortArray52 = org.apache.commons.lang3.Conversion.intToShortArray(54, (int) '5', shortArray44, (int) '6', (int) (short) -1);
        short[] shortArray55 = org.apache.commons.lang3.Conversion.intToShortArray(13, 8, shortArray52, 3, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long60 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray55, 1, (long) '0', (int) (short) 23, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long41 + "' != '" + 53L + "'", long41 == 53L);
        org.junit.Assert.assertNotNull(shortArray44);
        org.junit.Assert.assertArrayEquals(shortArray44, new short[] {});
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 97 + "'", int49 == 97);
        org.junit.Assert.assertNotNull(shortArray52);
        org.junit.Assert.assertArrayEquals(shortArray52, new short[] {});
        org.junit.Assert.assertNotNull(shortArray55);
        org.junit.Assert.assertArrayEquals(shortArray55, new short[] {});
    }

    @Test
    public void test08677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08677");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray14, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray14, (int) 'c', (short) 10, (int) (byte) 1, (int) '2');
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
    public void test08678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08678");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('1');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            short short11 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, 0, (short) (byte) -1, (int) 'b', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '8' + "'", char2 == '8');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '1' + "'", char3 == '1');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '1' + "'", char4 == '1');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '1' + "'", char5 == '1');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '8' + "'", char6 == '8');
    }

    @Test
    public void test08679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08679");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('4');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            long long7 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 0, 9223372034707619872L, (int) '6', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
    }

    @Test
    public void test08680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08680");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(1553L, 98, byteArray6, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, 3, byteArray6, (int) '1', (int) (byte) 100);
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
    public void test08681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08681");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: -1 is not within array length 4");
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
    public void test08682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08682");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("c", (int) 'c', (short) (byte) 100, (int) 'c', (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08683");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray3, 97, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 3);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '1' + "'", char8 == '1');
    }

    @Test
    public void test08684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08684");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        short short14 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray5, (int) '8', (short) 1, (int) '4', 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.longToBinary(100L, (int) '1', booleanArray5, 48, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray20, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 10 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertNotNull(booleanArray20);
        assertBooleanArrayEquals(booleanArray20, new boolean[] { false, true, false, false });
    }

    @Test
    public void test08685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08685");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) 'a', (int) 'b', "3", (-1), (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08686");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray(50, (-1), byteArray14, 98, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int22 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) 'a', (int) (byte) 10, (int) 'c', 100);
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
    public void test08687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08687");
        short[] shortArray2 = new short[] {};
        int int7 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray2, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray10 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray2, (int) (short) 1, (int) (byte) 0);
        long long15 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) 'b', 1553L, 10487362, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 32, 4, 2, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] {});
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] {});
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 1553L + "'", long15 == 1553L);
    }

    @Test
    public void test08688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08688");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray29, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        int int39 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray29, 13, 10487362, 32, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray42 = org.apache.commons.lang3.Conversion.intToByteArray(257, (int) '4', byteArray29, (int) (short) 100, (int) 'b');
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
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 100L + "'", long34 == 100L);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 10487362 + "'", int39 == 10487362);
    }

    @Test
    public void test08689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08689");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.longToBinary((long) 5, (int) '6', booleanArray7, 0, (int) (short) 1);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) '2', booleanArray7, 11, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.intToBinary((int) '2', (int) '1', booleanArray7, 23, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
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
    }

    @Test
    public void test08690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08690");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        byte byte20 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        short short26 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, (int) '6', (short) 0, 0, (int) (byte) 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        int int32 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) (short) -1, (int) '1', 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 1, 13, booleanArray8, 0, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '0' + "'", char15 == '0');
        org.junit.Assert.assertTrue("'" + byte20 + "' != '" + (byte) 1 + "'", byte20 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + short26 + "' != '" + (short) 0 + "'", short26 == (short) 0);
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 49 + "'", int32 == 49);
    }

    @Test
    public void test08691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08691");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] {};
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray7, (int) (short) -1, (int) (byte) 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray10, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) 'd', byteArray10, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(100L, 4, byteArray18, (int) '5', (int) (byte) -16);
        long long26 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray18, 13, (long) 10487362, (int) ' ', (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray29 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray18, (int) (short) 100, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 100L + "'", long15 == 100L);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 10487362L + "'", long26 == 10487362L);
    }

    @Test
    public void test08692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08692");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray20, (int) 'b', 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 35, byteArray26, 5, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'd', (int) '3', byteArray29, 257, (int) '0');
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
    public void test08693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08693");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", 23, 13, 98, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08694");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.longToByteArray(100L, 8, byteArray31, 10487362, (int) (short) 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, 50, byteArray31, (int) (byte) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long42 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray37, (int) (byte) 10, 6L, 50, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
    public void test08695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08695");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray0, (int) 'a', (byte) 100, 52, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08696");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("230000000000", 35, (long) (byte) 10, 0, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 35 out of bounds for length 12");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08697");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) 1, 12, "h5000000000", (int) '3', (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08698");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 257, (int) (short) 23, "23000000000", 49, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08699");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray24);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray24);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray24);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray24);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray24, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 35, booleanArray24, (int) '8', (int) (short) 23);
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
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '0' + "'", char26 == '0');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '8' + "'", char30 == '8');
    }

    @Test
    public void test08700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08700");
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
        byte[] byteArray57 = org.apache.commons.lang3.Conversion.intToByteArray(53, 8, byteArray43, (int) 'd', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID59 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray57, 54);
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
        org.junit.Assert.assertTrue("'" + long54 + "' != '" + 50L + "'", long54 == 50L);
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08701");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(10487362, 54, "000000ffffffffff", 10, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08702");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        byte byte20 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        short short26 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, (int) '6', (short) 0, 0, (int) (byte) 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        int int32 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) (short) -1, (int) '1', 0, 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, 32, booleanArray8, 23, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '0' + "'", char15 == '0');
        org.junit.Assert.assertTrue("'" + byte20 + "' != '" + (byte) 1 + "'", byte20 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + short26 + "' != '" + (short) 0 + "'", short26 == (short) 0);
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 49 + "'", int32 == 49);
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '2' + "'", char33 == '2');
    }

    @Test
    public void test08703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08703");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray17, 52, (long) 10, (int) '4', 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 257, 5, shortArray17, 13, (int) (short) -1);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(1553L, 1, shortArray17, 3, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray(99, (int) (byte) 1, shortArray17, 48, 5);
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
    public void test08704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08704");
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
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32);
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
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
    }

    @Test
    public void test08705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08705");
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
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.intToBinary(100, 5, booleanArray10, 53, 99);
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '1' + "'", char33 == '1');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '2' + "'", char34 == '2');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
    }

    @Test
    public void test08706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08706");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) -1, 51, "h5000000000", 23, (int) (byte) -16);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h5000000000" + "'", str5, "h5000000000");
    }

    @Test
    public void test08707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08707");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray12, 98, (long) '2', 0, (int) (short) -1);
        int int22 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (short) 0, 1, 53, 35);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray((long) 13, (int) (short) 257, byteArray12, (int) (short) 23, 53);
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 1 + "'", int22 == 1);
    }

    @Test
    public void test08708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08708");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray4, (int) ' ', (int) (byte) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray4, 12, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID25 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray4, 0);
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
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
    }

    @Test
    public void test08709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08709");
        short[] shortArray0 = new short[] {};
        int int5 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long10 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray0, 12, 4L, 8, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
    }

    @Test
    public void test08710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08710");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) '4', (-1), booleanArray10, (int) (short) 1, 0);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        long long35 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, 2, (long) '4', (int) ' ', 2);
        // The following exception was thrown during execution in test generation
        try {
            int int40 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, 0, 1, 52, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '0' + "'", char26 == '0');
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '2' + "'", char30 == '2');
        org.junit.Assert.assertTrue("'" + long35 + "' != '" + 52L + "'", long35 == 52L);
    }

    @Test
    public void test08711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08711");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('0');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 6, booleanArray5, 100, (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, 51, booleanArray8, (int) ' ', (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, false, false, false });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '0' + "'", char9 == '0');
    }

    @Test
    public void test08712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08712");
        int[] intArray7 = new int[] { (short) 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray7, (int) (byte) 0, (int) (byte) -1);
        int[] intArray18 = org.apache.commons.lang3.Conversion.longToIntArray((long) 32, 10, intArray15, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray(5L, 52, intArray18, (int) '5', (int) (byte) 100);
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
    public void test08713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08713");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("300001", (int) ' ', (byte) 1, 49, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08714");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 50, (int) '0', "00000000000000", (int) (byte) 0, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08715");
        short[] shortArray2 = new short[] {};
        int int7 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray2, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray10 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray2, (int) (short) 1, (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, (int) '0', (int) 'd', 100, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 8, (int) (byte) 23, (int) (byte) 10, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] {});
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 100 + "'", int15 == 100);
    }

    @Test
    public void test08716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08716");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 2);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3, (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 23 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test08717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08717");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        long long14 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) (byte) -1, 0L, (int) 'd', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.longToBinary(13L, 11, booleanArray3, (int) 'd', 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 0L + "'", long14 == 0L);
    }

    @Test
    public void test08718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08718");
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
            char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 98 is not within array length 6");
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
    }

    @Test
    public void test08719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08719");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 13, 50, "000000ffffffffff", 11, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08720");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 0, (long) (byte) 10, 11, (int) '2');
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) '1', byteArray7, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) '3', (short) (byte) -1, 51, 97);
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
    public void test08721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08721");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 54, (int) '4', "230000000000", 49, (int) (byte) -16);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "230000000000" + "'", str5, "230000000000");
    }

    @Test
    public void test08722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08722");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray5, (int) (byte) 0, (int) (byte) -1);
        int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray((long) 32, 10, intArray13, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 98, (long) 32, (int) '8', 35);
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
    public void test08723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08723");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', (int) '8', booleanArray12, (int) 'b', (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32);
        boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.intToBinary(10487362, 5, booleanArray32, 97, (int) (byte) 0);
        char char37 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        // The following exception was thrown during execution in test generation
        try {
            int int42 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray32, (int) '6', (-1), (int) (short) 10, 2);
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '8' + "'", char29 == '8');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '4' + "'", char33 == '4');
        org.junit.Assert.assertNotNull(booleanArray36);
        assertBooleanArrayEquals(booleanArray36, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '0' + "'", char37 == '0');
    }

    @Test
    public void test08724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08724");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", 0, (byte) 10, (int) '6', 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08725");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((-536788991L), 52, "h5000000000000000000", 3, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08726");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray(11, (int) (byte) 10, shortArray14, 1, (int) (byte) 0);
        short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray((long) 50, 2, shortArray33, (int) (short) -16, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray33, (int) (byte) 10, 4L, (int) '6', (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(shortArray36);
        org.junit.Assert.assertArrayEquals(shortArray36, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test08727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08727");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('8');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 3, booleanArray3, (int) 'a', 53);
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
    public void test08728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08728");
        boolean[] booleanArray2 = null;
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) -16, 8, booleanArray2, (int) '0', (int) (byte) -1);
        org.junit.Assert.assertNull(booleanArray5);
    }

    @Test
    public void test08729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08729");
        boolean[] booleanArray16 = new boolean[] { false, true, false, false, false, false };
        byte byte21 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray16, 1, (byte) 1, 5, 0);
        int int26 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray16, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray16);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray16, (int) '1', 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray16);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray16, (int) (byte) 1);
        boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', (int) '8', booleanArray16, (int) 'b', (int) (short) 0);
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray36);
        boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.intToBinary(10487362, 5, booleanArray36, 97, (int) (byte) 0);
        boolean[] booleanArray43 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, 12, booleanArray40, (int) '5', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray46 = org.apache.commons.lang3.Conversion.intToBinary((int) ' ', (int) (byte) 100, booleanArray43, (int) '4', 51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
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
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '8' + "'", char33 == '8');
        org.junit.Assert.assertNotNull(booleanArray36);
        assertBooleanArrayEquals(booleanArray36, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '4' + "'", char37 == '4');
        org.junit.Assert.assertNotNull(booleanArray40);
        assertBooleanArrayEquals(booleanArray40, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray43);
        assertBooleanArrayEquals(booleanArray43, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08730");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray7, (-1), (int) (short) 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray7, 1, (int) (byte) 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 23, (int) (byte) 10, booleanArray7, (int) '3', (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
    }

    @Test
    public void test08731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08731");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) -16, 48, "h0000000000", 13, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08732");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("23000000000", (int) '4', (short) 100, 11, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 52 out of bounds for length 11");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08733");
        short[] shortArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray5 = org.apache.commons.lang3.Conversion.intToShortArray((int) '3', 11, shortArray2, 5, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08734");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 1, 49, "3", 97, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08735");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        long long18 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) (byte) 100, (long) (short) 100, 0, (-1));
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        java.lang.Class<?> wildcardClass20 = booleanArray6.getClass();
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 100L + "'", long18 == 100L);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '0' + "'", char19 == '0');
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test08736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08736");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short36 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, 0, (short) 257, 13, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '0' + "'", char23 == '0');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '4' + "'", char26 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
    }

    @Test
    public void test08737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08737");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray12, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 51, (int) (short) 1, (int) '1', (int) (short) 23);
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
    }

    @Test
    public void test08738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08738");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("3", 98, (short) (byte) 23, 12, (int) (byte) -16);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 23 + "'", short5 == (short) 23);
    }

    @Test
    public void test08739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08739");
        int[] intArray13 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray13, 11, (int) (byte) 0);
        int[] intArray24 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray13, 100, 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, 50, intArray24, (int) (byte) -1, (int) (byte) -1);
        long long32 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray24, (int) (short) 0, 0L, (int) '0', (-1));
        int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray(1L, 0, intArray24, (int) '5', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long40 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray35, (int) (short) 100, 0L, (int) (byte) -1, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(intArray35);
        org.junit.Assert.assertArrayEquals(intArray35, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test08740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08740");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('1');
        long long10 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray5, 32, (long) 35, 32, (int) (short) 0);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.longToBinary((long) 53, 35, booleanArray5, 52, 0);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.longToBinary((long) '2', (int) 'd', booleanArray5, (int) 'a', 0);
        // The following exception was thrown during execution in test generation
        try {
            char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5, (int) (short) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -13 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, false, false });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 35L + "'", long10 == 35L);
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + '8' + "'", char11 == '8');
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { true, false, false, false });
    }

    @Test
    public void test08741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08741");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        byte[] byteArray8 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray5, (int) (short) -1, (int) (byte) 0);
        long long13 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) 'd', byteArray8, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray16, (int) (byte) 0, 0);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 100L + "'", long13 == 100L);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
    }

    @Test
    public void test08742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08742");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) '1', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray9, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) '4', byteArray9, 35, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray(0, (int) '8', byteArray28, 48, 4);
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
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08743");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'b' + "'", char12 == 'b');
    }

    @Test
    public void test08744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08744");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('d');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (short) 10, booleanArray3, (int) (byte) -1, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray3, 1, (byte) -16, (int) 'b', (-16));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '6' + "'", char8 == '6');
    }

    @Test
    public void test08745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08745");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 100, (long) '#', (int) (byte) -1, (int) (short) -1);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray((long) 6, (int) (short) -1, byteArray4, 97, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID19 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray4, 23);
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
    public void test08746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08746");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray7, 10, 0);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 3, booleanArray14, 5, (int) (short) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'b' + "'", char18 == 'b');
    }

    @Test
    public void test08747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08747");
        boolean[] booleanArray2 = new boolean[] { true, false };
        char char3 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray2);
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray2);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray2);
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] { true, false });
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '2' + "'", char3 == '2');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '1' + "'", char4 == '1');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '1' + "'", char5 == '1');
    }

    @Test
    public void test08748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08748");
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
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) -1, 0, byteArray7, (int) (short) -16, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -16 out of bounds for length 2");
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
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertTrue("'" + short33 + "' != '" + (short) 1 + "'", short33 == (short) 1);
    }

    @Test
    public void test08749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08749");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: -16 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '2' + "'", char9 == '2');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '2' + "'", char10 == '2');
    }

    @Test
    public void test08750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08750");
        short[] shortArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray5 = org.apache.commons.lang3.Conversion.intToShortArray(3, 35, shortArray2, (int) (short) 257, (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08751");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray16, 48, 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.intToShortArray(32, 4, shortArray16, (int) (short) 100, (int) (short) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray(13, 32, shortArray16, 53, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.intToShortArray((int) ' ', 51, shortArray16, (int) (short) 0, 35);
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
    public void test08752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08752");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        long long28 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, 52, 54307L, (int) '8', 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, (int) '8', booleanArray8, 50, (int) (short) 0);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray33);
        // The following exception was thrown during execution in test generation
        try {
            long long39 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray33, 3, (long) (short) 0, (int) 'c', (int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 54307L + "'", long28 == 54307L);
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '2' + "'", char34 == '2');
    }

    @Test
    public void test08753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08753");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, (int) (byte) -16, "h500000000000", (int) (byte) -1, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08754");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('4');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, (int) (byte) 0);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            short short11 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, (int) '2', (short) -16, (int) (short) 10, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '2' + "'", char5 == '2');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '4' + "'", char6 == '4');
    }

    @Test
    public void test08755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08755");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 3, (int) 'c', "00000000000", 257, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08756");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("", 35, (short) 1, 4, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08757");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        long long21 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) '0', (long) 100, (int) '0', 0);
        long long26 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 52, 97L, (int) 'd', (-1));
        int[] intArray29 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, (int) 'b', intArray11, (int) (short) -1, (int) (short) -1);
        int[] intArray32 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 257, 3, intArray11, (int) (short) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) 52, (int) 'a', intArray32, (int) (byte) 0, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 0L + "'", long16 == 0L);
        org.junit.Assert.assertTrue("'" + long21 + "' != '" + 100L + "'", long21 == 100L);
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 97L + "'", long26 == 97L);
        org.junit.Assert.assertNotNull(intArray29);
        org.junit.Assert.assertArrayEquals(intArray29, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray32);
        org.junit.Assert.assertArrayEquals(intArray32, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test08758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08758");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        int int28 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (-1), (int) '4', 4, (int) (short) -1);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, (int) (byte) 1);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            short short38 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, 10487362, (short) (byte) -16, (int) (byte) 23, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 52 + "'", int28 == 52);
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '2' + "'", char30 == '2');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '1' + "'", char32 == '1');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '2' + "'", char33 == '2');
    }

    @Test
    public void test08759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08759");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h2300000000000", 4, (byte) -16, (int) '5', (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08760");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        java.lang.Class<?> wildcardClass11 = booleanArray7.getClass();
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '2' + "'", char9 == '2');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '2' + "'", char10 == '2');
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test08761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08761");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 0, (int) '8', "h2300000000000", (int) (short) 1, (int) (short) -16);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h2300000000000" + "'", str5, "h2300000000000");
    }

    @Test
    public void test08762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08762");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char32 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        byte byte39 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, (int) 'b', (byte) -16, 100, 0);
        boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 1, (int) '1', booleanArray12, (int) '2', 0);
        char char43 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            long long48 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, 100, (long) (byte) 23, (int) (short) -1, (int) (byte) 23);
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
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '0' + "'", char32 == '0');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '4' + "'", char34 == '4');
        org.junit.Assert.assertTrue("'" + byte39 + "' != '" + (byte) -16 + "'", byte39 == (byte) -16);
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char43 + "' != '" + '2' + "'", char43 == '2');
    }

    @Test
    public void test08763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08763");
        byte[] byteArray2 = new byte[] {};
        byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray2, (int) (short) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) '4', (int) '1', (int) (short) -1, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
    }

    @Test
    public void test08764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08764");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray31, (-1), (int) (byte) 0);
        long long39 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray31, (int) '5', (long) 5, 0, 0);
        boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 0, booleanArray31, 53, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long47 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray31, (int) (short) 100, 99L, 23, (int) '8');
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
        org.junit.Assert.assertTrue("'" + long39 + "' != '" + 5L + "'", long39 == 5L);
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08765");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('8');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -16, 100, booleanArray3, 52, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false, true });
    }

    @Test
    public void test08766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08766");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h2300000000000d0000000", (-16), (long) (short) 257, (int) 'b', 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08767");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        long long21 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, (int) (short) 10, 0L, 52, (int) (byte) -1);
        int int26 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, 11, 4, (int) '4', 0);
        int int31 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) '1', (int) 'd', (int) (short) -1, 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) (short) 1, byteArray8, 48, (int) (byte) 0);
        long long39 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, (int) (byte) -16, (long) (-16), 54, (-1));
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray42 = org.apache.commons.lang3.Conversion.longToByteArray((long) 97, 4, byteArray8, (int) (byte) -16, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long21 + "' != '" + 0L + "'", long21 == 0L);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 4 + "'", int26 == 4);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 100 + "'", int31 == 100);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long39 + "' != '" + (-16L) + "'", long39 == (-16L));
    }

    @Test
    public void test08768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08768");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000000000000", (int) 'a', (byte) 100, 51, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08769");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) (short) -1, byteArray28, 8, 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.longToByteArray((long) 13, (int) (byte) 0, byteArray31, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray(50L, 97, byteArray31, 13, 257);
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
    public void test08770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08770");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, (int) '0', (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08771");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray11);
        // The following exception was thrown during execution in test generation
        try {
            byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray11, (int) '1', (byte) -1, 6, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'd' + "'", char12 == 'd');
    }

    @Test
    public void test08772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08772");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) '8', (short) 1, (int) '4', 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray3, (int) (byte) 0, (byte) 100, 35, 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 1 + "'", short12 == (short) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '4' + "'", char13 == '4');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 100 + "'", byte19 == (byte) 100);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
    }

    @Test
    public void test08773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08773");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, (int) (short) 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray12, (int) '1', 0);
        long long32 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) (byte) 0, (long) '1', 5, (int) (byte) 1);
        boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -16, (int) '0', booleanArray12, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) -16, 23, booleanArray12, 97, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 17L + "'", long32 == 17L);
        org.junit.Assert.assertNotNull(booleanArray35);
        assertBooleanArrayEquals(booleanArray35, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08774");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.longToBinary((long) 5, (int) '6', booleanArray3, 0, (int) (short) 1);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9, 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray9);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray9);
        // The following exception was thrown during execution in test generation
        try {
            short short18 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray9, 100, (short) (byte) 100, (int) '2', 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + '5' + "'", char11 == '5');
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'a' + "'", char12 == 'a');
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'a' + "'", char13 == 'a');
    }

    @Test
    public void test08775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08775");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) 'c', (int) (short) -16, "00000000000000", (int) (short) 23, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 23 out of bounds for length 14");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08776");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) (short) -1, (-1), (int) (byte) -1, (-1));
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray(2, 51, shortArray12, (int) '0', 6);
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
    public void test08777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08777");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) (short) -1, byteArray26, 8, 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) 13, (int) (byte) 0, byteArray29, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int37 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray32, (int) (byte) 23, (int) '8', 49, 32);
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
    public void test08778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08778");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27);
        int int33 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray27, (int) '4', 11, (int) (byte) 1, (int) (short) -1);
        byte byte38 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray27, (int) (byte) 0, (byte) 100, (int) (short) -1, (int) (byte) 0);
        char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray27);
        char char40 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray27);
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
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '2' + "'", char39 == '2');
        org.junit.Assert.assertTrue("'" + char40 + "' != '" + '4' + "'", char40 == '4');
    }

    @Test
    public void test08779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08779");
        boolean[] booleanArray2 = new boolean[] { true, false };
        char char3 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray2);
        short short8 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray2, 3, (short) (byte) -1, (int) 'd', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray2, (int) (short) -16, (byte) 1, (int) '8', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] { true, false });
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '2' + "'", char3 == '2');
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) -1 + "'", short8 == (short) -1);
    }

    @Test
    public void test08780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08780");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("00000000000", (int) (short) -1, (int) (short) 10, (int) (byte) 0, 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test08781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08781");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray10, (int) '1', 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 49, (int) (short) 10, booleanArray10, (int) '1', (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08782");
        int[] intArray11 = new int[] { (short) 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray11, (-1), (int) (short) -1);
        long long24 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray11, (int) '8', 0);
        long long32 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) '8', (long) 50, 11, (int) (byte) -1);
        int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) 100, 0, intArray11, (int) '4', 0);
        int[] intArray38 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, 35, intArray35, (int) (short) 100, 0);
        int[] intArray41 = org.apache.commons.lang3.Conversion.longToIntArray(56L, 35, intArray35, (int) (byte) -16, (int) (byte) -16);
        long long46 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray41, (int) (short) 257, (long) 'a', 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long51 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray41, 51, (long) 6, (int) (short) 23, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(intArray41);
        org.junit.Assert.assertArrayEquals(intArray41, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long46 + "' != '" + 97L + "'", long46 == 97L);
    }

    @Test
    public void test08783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08783");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray22);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray22);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray22, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            byte byte31 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray22, 97, (byte) 100, (int) (short) 0, (int) '8');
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
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '8' + "'", char26 == '8');
    }

    @Test
    public void test08784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08784");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        short short16 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, 1, (short) (byte) 1, 53, (int) (short) 0);
        java.lang.Class<?> wildcardClass17 = booleanArray6.getClass();
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + short16 + "' != '" + (short) 1 + "'", short16 == (short) 1);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test08785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08785");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray26, (int) ' ', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 54, byteArray29, (int) (byte) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID34 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray32, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
    public void test08786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08786");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        long long28 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, 52, 54307L, (int) '8', 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.intToBinary(1, (int) '4', booleanArray8, 4, (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 54307L + "'", long28 == 54307L);
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
    }

    @Test
    public void test08787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08787");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 100, 1, "", (int) (byte) 10, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08788");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) ' ', (int) '6', "", 10487362, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08789");
        int[] intArray15 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray15, 11, (int) (byte) 0);
        int[] intArray26 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray15, 100, 0);
        int[] intArray29 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, 50, intArray26, (int) (byte) -1, (int) (byte) -1);
        int[] intArray32 = org.apache.commons.lang3.Conversion.longToIntArray((long) 32, (int) 'b', intArray26, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 56, intArray26, 35, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 0L + "'", long20 == 0L);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray26);
        org.junit.Assert.assertArrayEquals(intArray26, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray29);
        org.junit.Assert.assertArrayEquals(intArray29, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray32);
        org.junit.Assert.assertArrayEquals(intArray32, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test08790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08790");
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
        java.lang.Class<?> wildcardClass34 = booleanArray10.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test08791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08791");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, 97, "h230000000000f", (int) ' ', 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08792");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray18, (int) 'b', 0);
        long long29 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray24, (int) (byte) 0, (long) 1, (int) '2', (int) (short) -1);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) 'c', byteArray24, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long37 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray24, (int) (short) 1, (long) '0', (int) '0', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long29 + "' != '" + 1L + "'", long29 == 1L);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08793");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(6, 53, "", (int) '0', 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08794");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        short short24 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, (int) '6', (short) 0, 0, (int) (byte) 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        int int30 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) (short) -1, (int) '1', 0, 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + byte18 + "' != '" + (byte) 1 + "'", byte18 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + short24 + "' != '" + (short) 0 + "'", short24 == (short) 0);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 49 + "'", int30 == 49);
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '4' + "'", char32 == '4');
    }

    @Test
    public void test08795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08795");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray7, (-1), (int) (short) 0);
        byte byte16 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray11, 11, (byte) 10, 5, 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11, 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.shortToBinary((short) 100, (int) (byte) 1, booleanArray11, (int) '#', (int) (short) 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray22);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray22);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) '1', (int) ' ', booleanArray22, (int) (short) 1, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '2' + "'", char8 == '2');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + byte16 + "' != '" + (byte) 10 + "'", byte16 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
    }

    @Test
    public void test08796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08796");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 1, byteArray21, (int) '4', 0);
        short short29 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray21, (int) (short) 1, (short) -16, 50, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'c', (int) '6', byteArray21, (int) '0', 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
        org.junit.Assert.assertTrue("'" + short29 + "' != '" + (short) -16 + "'", short29 == (short) -16);
    }

    @Test
    public void test08797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08797");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32, 1);
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray32, (int) '5', 54L, (int) '8', 11);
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
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '8' + "'", char36 == '8');
    }

    @Test
    public void test08798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08798");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray8, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray23, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 100 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
    public void test08799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08799");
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
            java.util.UUID uUID27 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray25, 0);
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
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08800");
        boolean[] booleanArray16 = new boolean[] { false, true, false, false, false, false };
        byte byte21 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray16, 1, (byte) 1, 5, 0);
        int int26 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray16, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray16);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray16, (int) '1', 0);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray16, 52, (int) (byte) -1);
        boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray33, (int) (short) 100, 0);
        boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.shortToBinary((short) 0, (int) (short) 10, booleanArray33, 6, (int) (byte) 0);
        char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray39, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray44 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 49, booleanArray39, 4, 13);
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
        org.junit.Assert.assertNotNull(booleanArray39);
        assertBooleanArrayEquals(booleanArray39, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '2' + "'", char41 == '2');
    }

    @Test
    public void test08801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08801");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray5, (int) (short) 1, 0);
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, (int) (short) 100, 1553L, (int) '3', 0);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { 53 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 1553L + "'", long16 == 1553L);
    }

    @Test
    public void test08802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08802");
        java.util.UUID uUID4 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, 0, 2, (int) ' ', 52);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray5, 4, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -16, 5, byteArray5, 0, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray((long) 56, 6, byteArray5, (-1), 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) -1 + "'", short10 == (short) -1);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 2 + "'", int15 == 2);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
    }

    @Test
    public void test08803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08803");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("8c004100000", (int) (byte) -16, (byte) 23, (int) '#', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 23 + "'", byte5 == (byte) 23);
    }

    @Test
    public void test08804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08804");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -16, 99, "h500000000000", (int) (short) 23, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08805");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, (int) ' ', "23000000000", 12, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08806");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = new byte[] {};
        short short6 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray1, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray1, 0, 2, (int) ' ', 52);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, 4, 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray1, 0, 10, (int) (byte) 100, (int) (byte) 0);
        int int24 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray1, (int) (byte) -1, 98, (int) (short) 0, (-16));
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID26 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray1, 8);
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
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 10 + "'", int19 == 10);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 98 + "'", int24 == 98);
    }

    @Test
    public void test08807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08807");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) -1, (int) '5', booleanArray8, 52, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
    }

    @Test
    public void test08808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08808");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("300001", (int) (byte) -1, (byte) 0, 99, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08809");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h0000000000", (int) '5', (byte) 1, (int) (byte) 10, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08810");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) '4', (int) (byte) -1, "ff", 10, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08811");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray11, 100, 0);
        int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', 52, intArray11, 10487362, 0);
        long long30 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 0, (long) '1', 4, (int) (byte) 1);
        long long35 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) '6', 35L, 53, (int) (short) 0);
        long long40 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) '8', 97L, (int) '6', 0);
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
        org.junit.Assert.assertTrue("'" + long40 + "' != '" + 97L + "'", long40 == 97L);
    }

    @Test
    public void test08812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08812");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray10 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray7, 97, 0);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray10, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (byte) 1, booleanArray13, (int) 'c', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, false });
    }

    @Test
    public void test08813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08813");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray7, (-1), (int) (short) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.longToBinary((long) '2', 0, booleanArray11, 52, (int) (byte) 0);
        boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.shortToBinary((short) 0, (int) (short) 1, booleanArray18, (int) (byte) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray21, 54);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 54 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '2' + "'", char8 == '2');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '4' + "'", char12 == '4');
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '4' + "'", char13 == '4');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
        org.junit.Assert.assertNotNull(booleanArray18);
        assertBooleanArrayEquals(booleanArray18, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray21);
        assertBooleanArrayEquals(booleanArray21, new boolean[] { false, true, false, false });
    }

    @Test
    public void test08814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08814");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray5, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        long long15 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray9, (int) (short) 100, 97L, (int) ' ', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.longToBinary(52L, (int) '5', booleanArray9, (int) 'c', (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '4' + "'", char6 == '4');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '4' + "'", char10 == '4');
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 97L + "'", long15 == 97L);
    }

    @Test
    public void test08815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08815");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 257, 98, "", 10, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08816");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('1');
        long long10 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray5, 32, (long) 35, 32, (int) (short) 0);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.longToBinary((long) 53, 35, booleanArray5, 52, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.longToBinary((long) '#', (-16), booleanArray5, 2, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray5, (int) (short) -16, 13, 12, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, false, false });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 35L + "'", long10 == 35L);
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + '8' + "'", char11 == '8');
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, false, false });
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '8' + "'", char15 == '8');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '1' + "'", char16 == '1');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '8' + "'", char17 == '8');
        org.junit.Assert.assertNotNull(booleanArray20);
        assertBooleanArrayEquals(booleanArray20, new boolean[] { true, false, false, false });
    }

    @Test
    public void test08817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08817");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID3 = null;
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID3, byteArray6, (int) '1', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '1', byteArray6, 52, (int) (byte) 0);
        short short27 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray22, 100, (short) 0, (int) (short) -1, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray22, (int) 'd', (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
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
        org.junit.Assert.assertTrue("'" + short27 + "' != '" + (short) 0 + "'", short27 == (short) 0);
    }

    @Test
    public void test08818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08818");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 0, (int) '2', "000000ffffffffff", (int) '2', 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "000000ffffffffff" + "'", str5, "000000ffffffffff");
    }

    @Test
    public void test08819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08819");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        int int28 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (-1), (int) '4', 4, (int) (short) -1);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            int int35 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) (short) 257, (int) '8', (int) '#', 48);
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
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 52 + "'", int28 == 52);
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '2' + "'", char30 == '2');
    }

    @Test
    public void test08820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08820");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('4');
        byte byte6 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, 10487362, (byte) -16, 8, (int) (byte) -1);
        java.lang.Class<?> wildcardClass7 = booleanArray1.getClass();
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, true, false });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) -16 + "'", byte6 == (byte) -16);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test08821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08821");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray10, 10, (int) (short) -1);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (-1), 8, booleanArray10, 23, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 23 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '2' + "'", char28 == '2');
    }

    @Test
    public void test08822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08822");
        java.util.UUID uUID2 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray9, 0, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray9, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray20, 50, 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) (short) -16, byteArray20, 3, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short31 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray20, 0, (short) -16, (int) 'c', 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08823");
        short[] shortArray13 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray13, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray13, (int) 'd', (int) (short) 0);
        int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray21, (int) '5', (int) '0', 10487362, 0);
        short[] shortArray29 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, (int) (short) 1, shortArray21, (int) '6', 0);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.longToShortArray((long) 0, 11, shortArray29, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray(35, 23, shortArray32, (int) (byte) -1, 53);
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
    public void test08824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08824");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) -1, 32, "h5000000000", 12, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08825");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.longToShortArray(10487362L, (int) (short) 0, shortArray6, 13, 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray(6, 100, shortArray6, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray(0, (int) '5', shortArray6, 100, 48);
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
    }

    @Test
    public void test08826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08826");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        long long36 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray31, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        byte[] byteArray39 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 0, 97, byteArray31, 97, 0);
        long long44 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray31, (int) (short) 10, 97L, 3, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray47 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 23, 23, byteArray31, 2, (int) (short) 23);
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
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 100L + "'", long36 == 100L);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long44 + "' != '" + 97L + "'", long44 == 97L);
    }

    @Test
    public void test08827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08827");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", (int) 'd', 56, (int) (byte) -1, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08828");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 0, byteArray20, 13, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 23, (int) (short) -1, byteArray23, 51, 54);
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
    public void test08829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08829");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) '4', (int) '#', intArray5, (int) (short) -1, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 48, (long) (byte) 10, (int) 'b', (int) 'b');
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
    public void test08830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08830");
        short[] shortArray8 = new short[] {};
        int int13 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray8, (int) (short) 1, (int) (byte) 0);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray16, (int) (short) 100, 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.longToShortArray(9223372034707619872L, 50, shortArray19, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray((int) '8', (int) (byte) 1, shortArray19, (-16), (int) 'a');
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
        org.junit.Assert.assertNotNull(shortArray22);
        org.junit.Assert.assertArrayEquals(shortArray22, new short[] {});
    }

    @Test
    public void test08831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08831");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 23, (int) (short) 0, "00000000000", 0, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08832");
        short[] shortArray10 = new short[] {};
        int int15 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray10, (int) (short) 1, (int) (byte) 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray18, (int) (short) 100, 0);
        int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray21, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray29 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray21, 1, (int) (byte) 0);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray29, (int) '0', (int) (short) -1);
        short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray(97, 53, shortArray32, (int) (short) 1, 0);
        long long40 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray35, (int) (byte) 10, (long) 10487362, (int) (short) 10, (int) (byte) 0);
        long long45 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray35, (int) (byte) 0, 17L, (int) '0', (-1));
        long long50 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray35, 32, (long) (short) 0, 51, (int) (byte) 0);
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
        org.junit.Assert.assertTrue("'" + long40 + "' != '" + 10487362L + "'", long40 == 10487362L);
        org.junit.Assert.assertTrue("'" + long45 + "' != '" + 17L + "'", long45 == 17L);
        org.junit.Assert.assertTrue("'" + long50 + "' != '" + 0L + "'", long50 == 0L);
    }

    @Test
    public void test08833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08833");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("000000ffffffffff", (-16), 9223372034707619872L, (int) (byte) 23, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -16 out of bounds for length 16");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08834");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray0, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08835");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '1', byteArray7, 52, (int) (byte) 0);
        short short28 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray23, 100, (short) 0, (int) (short) -1, 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, (int) (short) 0, byteArray23, 4, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short36 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray23, (int) '1', (short) (byte) 100, 48, 10487362);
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
        org.junit.Assert.assertTrue("'" + short28 + "' != '" + (short) 0 + "'", short28 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08836");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] {};
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray7, 52, (int) (byte) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 8, byteArray7, 50, (int) (byte) -1);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray((long) 100, 10, byteArray7, 100, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray29 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray26, 4, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) -1 + "'", short12 == (short) -1);
        org.junit.Assert.assertTrue("'" + short17 + "' != '" + (short) 0 + "'", short17 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
    }

    @Test
    public void test08837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08837");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) '3', booleanArray2, 99, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08838");
        java.util.UUID uUID4 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray9, 0, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray17, (int) (short) 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.longToByteArray((long) 49, 6, byteArray17, (int) (byte) 0, 2);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray((long) ' ', (int) 'a', byteArray23, (int) (short) 10, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 0, (byte) 0 });
    }

    @Test
    public void test08839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08839");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char21 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.shortToBinary((short) 0, 51, booleanArray8, 10, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '0' + "'", char21 == '0');
    }

    @Test
    public void test08840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08840");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        short short28 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray23, (int) '8', (short) (byte) 1, (int) '5', (int) (byte) 0);
        int int33 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray23, (int) ' ', (int) '1', (-1), 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.longToByteArray((long) 100, 5, byteArray23, 2, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 2 out of bounds for length 2");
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
        org.junit.Assert.assertTrue("'" + short28 + "' != '" + (short) 1 + "'", short28 == (short) 1);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 49 + "'", int33 == 49);
    }

    @Test
    public void test08841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08841");
        java.util.UUID uUID2 = null;
        byte[] byteArray7 = new byte[] {};
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray7, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray10, (-1), (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray13, 98, (long) '2', 0, (int) (short) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 10, (int) (byte) 10, byteArray13, (int) '2', 0);
        java.lang.Class<?> wildcardClass25 = byteArray24.getClass();
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 50L + "'", long18 == 50L);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test08842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08842");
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
            boolean[] booleanArray55 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 23, 6, booleanArray38, 35, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
    public void test08843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08843");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray5, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        long long15 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray9, (int) (short) 100, 97L, (int) ' ', (int) (byte) -1);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, (int) '4', booleanArray9, (int) '1', (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '4' + "'", char6 == '4');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '4' + "'", char10 == '4');
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 97L + "'", long15 == 97L);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
    }

    @Test
    public void test08844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08844");
        int[] intArray9 = new int[] { '5' };
        int[] intArray12 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray9, (-1), (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) '4', (int) '#', intArray9, (int) (short) -1, (int) (short) 0);
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, 4, (long) (-1), 8, (int) (byte) -1);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray(0L, (int) '0', intArray15, (int) '8', (int) (byte) 0);
        long long28 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray23, (int) ' ', (long) 11, (int) '2', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray31 = org.apache.commons.lang3.Conversion.longToIntArray((long) 257, (int) 'b', intArray23, (int) 'd', (int) 'a');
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
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + (-1L) + "'", long20 == (-1L));
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new int[] { 53 });
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 11L + "'", long28 == 11L);
    }

    @Test
    public void test08845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08845");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 99, (int) '1', "", (int) '1', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08846");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("000000ffffffffff", (int) (byte) 0, (short) 0, (int) '3', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08847");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, 0, (long) 'd', (int) (byte) 1, (int) (short) 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary(10487362, (int) 'd', booleanArray8, (-16), (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '0' + "'", char15 == '0');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '0' + "'", char16 == '0');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '4' + "'", char17 == '4');
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 100L + "'", long22 == 100L);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
    }

    @Test
    public void test08848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08848");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 100, (long) '#', (int) (byte) -1, (int) (short) -1);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray((long) 6, (int) (short) -1, byteArray4, 97, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long22 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray17, 10487362, (long) 6, (-16), 6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10487362 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test08849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08849");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) -1, 50, shortArray14, 32, (int) (short) -1);
        int int38 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray33, 0, (int) 'c', 49, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.intToShortArray(12, 35, shortArray33, (int) 'b', (int) '2');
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
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 99 + "'", int38 == 99);
    }

    @Test
    public void test08850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08850");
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
            int int39 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) '8', (int) '2', (int) (short) 0, (int) '#');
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
    public void test08851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08851");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(10, (int) 'c', "0", 100, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08852");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.shortToBinary((short) 0, 56, booleanArray2, 23, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08853");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray14, 48, 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.intToShortArray(32, 4, shortArray14, (int) (short) 100, (int) (short) 0);
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray(97L, 32, shortArray28, (int) (byte) 100, (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray28, (-16), (long) 257, 56, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test08854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08854");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        short short28 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, 13, (short) 100, 13, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -16, (int) (byte) -1, byteArray7, 32, (int) 'a');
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
        org.junit.Assert.assertTrue("'" + short28 + "' != '" + (short) 100 + "'", short28 == (short) 100);
    }

    @Test
    public void test08855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08855");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) 50, (int) '4', shortArray12, (int) '0', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.intToShortArray((int) '4', (int) (byte) 0, shortArray23, 0, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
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
    public void test08856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08856");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray17, 0, (int) (short) 0);
        long long25 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray20, 0, (long) ' ', 257, 257);
        // The following exception was thrown during execution in test generation
        try {
            int int30 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray20, (-1), 0, (int) (short) -16, (int) (byte) 23);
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
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertTrue("'" + long25 + "' != '" + 32L + "'", long25 == 32L);
    }

    @Test
    public void test08857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08857");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, 4, booleanArray2, 23, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08858");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.longToBinary(4L, 1, booleanArray8, 98, (int) (byte) -16);
        int int23 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray18, (int) '#', 53, (int) 'c', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short28 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray18, 56, (short) (byte) 1, (int) (byte) -1, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
        org.junit.Assert.assertNotNull(booleanArray18);
        assertBooleanArrayEquals(booleanArray18, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 53 + "'", int23 == 53);
    }

    @Test
    public void test08859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08859");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        byte[] byteArray8 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray5, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray11 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray8, (-1), (int) (byte) 0);
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) '2', (int) '4', (int) (short) 1, 0);
        long long21 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, 0, (long) '8', 35, (int) 'a');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray8, 52, (int) (short) 1);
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
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + long21 + "' != '" + 56L + "'", long21 == 56L);
    }

    @Test
    public void test08860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08860");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray10 = org.apache.commons.lang3.Conversion.longToBinary(51L, (int) (byte) -1, booleanArray5, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, (int) (short) -16, booleanArray10, 98, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 98 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, false, true, true });
    }

    @Test
    public void test08861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08861");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("000000ffffffffff", 32, (byte) -16, (int) '8', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08862");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h230000000000f", 10487362, 0L, (int) (short) 100, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08863");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('1');
        long long8 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, 32, (long) 35, 32, (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.longToBinary((long) 53, 35, booleanArray3, 52, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, false, false });
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35L + "'", long8 == 35L);
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '8' + "'", char9 == '8');
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, false, false });
    }

    @Test
    public void test08864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08864");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray5, (-1), (int) (short) -1);
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -16, 54, intArray5, 1, 6);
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
    public void test08865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08865");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 23, 49, "00000000000", (int) '#', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08866");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.longToShortArray(10487362L, (int) (short) 0, shortArray4, 13, 0);
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) (byte) 0, (int) 'd', (int) (byte) -16, (int) '6');
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) '6', (int) '0', shortArray12, (int) (short) 1, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 100 + "'", int17 == 100);
    }

    @Test
    public void test08867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08867");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) '8', (short) 1, (int) '4', 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3, 0);
        java.lang.Class<?> wildcardClass18 = booleanArray3.getClass();
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 1 + "'", short12 == (short) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '4' + "'", char13 == '4');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test08868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08868");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, 2, "h5000000000", 0, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08869");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('d');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (short) 10, booleanArray3, (int) (byte) -1, 0);
        int int11 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, (int) 'd', (int) '2', 100, (int) (short) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 1);
        // The following exception was thrown during execution in test generation
        try {
            int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, 6, (int) (short) 100, (-1), (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 50 + "'", int11 == 50);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '6' + "'", char13 == '6');
    }

    @Test
    public void test08870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08870");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (short) -16, 51, "000000ffffffffff", (int) '0', 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08871");
        boolean[] booleanArray10 = new boolean[] { true, false, true, true };
        char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray10, 8, (int) (byte) 0);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 100, booleanArray15, (int) (short) 1, 0);
        boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 10, (int) '8', booleanArray15, 4, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray15);
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + 'd' + "'", char11 == 'd');
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'b' + "'", char12 == 'b');
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray18);
        assertBooleanArrayEquals(booleanArray18, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray21);
        assertBooleanArrayEquals(booleanArray21, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + 'b' + "'", char22 == 'b');
    }

    @Test
    public void test08872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08872");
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
        char char43 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray39);
        char char44 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray39);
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
        org.junit.Assert.assertTrue("'" + char43 + "' != '" + '0' + "'", char43 == '0');
        org.junit.Assert.assertTrue("'" + char44 + "' != '" + '0' + "'", char44 == '0');
    }

    @Test
    public void test08873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08873");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.longToBinary((long) 5, (int) '6', booleanArray3, 0, (int) (short) 1);
        int int14 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, 53, (int) '1', (int) (short) 0, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            byte byte20 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray3, 51, (byte) 0, 6, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 49 + "'", int14 == 49);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '5' + "'", char15 == '5');
    }

    @Test
    public void test08874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08874");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray5, (int) '2', 0);
        short short26 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray21, (int) '8', (short) (byte) 1, (int) '5', (int) (byte) 0);
        long long31 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray21, 4, (long) '#', (int) '1', 0);
        int int36 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray21, 10487362, 0, 4, (-1));
        long long41 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray21, (int) (byte) 10, (long) 48, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID43 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray21, (int) (byte) 1);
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
        org.junit.Assert.assertTrue("'" + long41 + "' != '" + 48L + "'", long41 == 48L);
    }

    @Test
    public void test08875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08875");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("23000000000", (int) '#', (byte) 100, (int) '8', 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08876");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 100, (int) '#', "300001", (int) (byte) 0, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08877");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 257, 4, "", 97, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08878");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '1', byteArray7, 52, (int) (byte) 0);
        short short28 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray23, 100, (short) 0, (int) (short) -1, 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, (int) (short) 0, byteArray23, 4, 0);
        long long36 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray23, (int) (byte) 10, 32L, (int) (byte) 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short41 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray23, (int) (byte) 10, (short) -16, (int) (short) 0, (int) (short) 23);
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
        org.junit.Assert.assertTrue("'" + short28 + "' != '" + (short) 0 + "'", short28 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 32L + "'", long36 == 32L);
    }

    @Test
    public void test08879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08879");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray21, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray((long) 53, 49, byteArray24, 32, (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray(98L, (-1), byteArray27, 35, (-1));
        // The following exception was thrown during execution in test generation
        try {
            int int35 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray30, (int) (short) 23, (int) (byte) -16, 12, (int) (short) 23);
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
    }

    @Test
    public void test08880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08880");
        boolean[] booleanArray2 = new boolean[] { true, false };
        char char3 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray2);
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray2);
        // The following exception was thrown during execution in test generation
        try {
            char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray2, (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 23 is not within array length 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] { true, false });
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '2' + "'", char3 == '2');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
    }

    @Test
    public void test08881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08881");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray5, (int) '2', 0);
        int int26 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) 'd', (int) (byte) -1, (int) (short) -1, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int31 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, 1, (int) (byte) -1, (int) (short) 0, (int) (byte) 100);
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
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
    }

    @Test
    public void test08882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08882");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long27 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray4, 10, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long35 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray30, (int) '3', (long) 99, (int) (short) 10, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) -1 + "'", short9 == (short) -1);
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 0 + "'", short14 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertTrue("'" + short22 + "' != '" + (short) 0 + "'", short22 == (short) 0);
        org.junit.Assert.assertTrue("'" + long27 + "' != '" + (-1L) + "'", long27 == (-1L));
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
    }

    @Test
    public void test08883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08883");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 6, (int) '3', "h2300000000000", 0, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08884");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray0, 0, (short) (byte) 10, (int) (byte) -1, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08885");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(11, (int) '4', booleanArray5, 48, (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        // The following exception was thrown during execution in test generation
        try {
            long long18 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray5, 35, (-1L), (int) 'b', (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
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
    public void test08886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08886");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, 100, "00000000000", (int) 'c', 51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08887");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 48, 0L, (int) '0', (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08888");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=98");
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
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '0' + "'", char23 == '0');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '4' + "'", char26 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '0' + "'", char27 == '0');
    }

    @Test
    public void test08889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08889");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        byte byte30 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 54, (byte) 100, 1, (int) (byte) -16);
        int int35 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) (byte) 1, 32, (int) (short) -1, 0);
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
        org.junit.Assert.assertTrue("'" + byte30 + "' != '" + (byte) 100 + "'", byte30 == (byte) 100);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 32 + "'", int35 == 32);
    }

    @Test
    public void test08890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08890");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, 5);
        long long24 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray12, 98, (int) (byte) 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27, 0);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, 3, booleanArray27, (int) (short) 0, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.intToBinary(5, (int) 'c', booleanArray27, (int) 'b', (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '0' + "'", char19 == '0');
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 100L + "'", long24 == 100L);
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { true, true, false, false, false, false });
    }

    @Test
    public void test08891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08891");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) (byte) 10, booleanArray3, (int) 'b', (int) (short) 0);
        int int12 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray7, (int) (byte) 100, (int) (byte) 100, 0, (int) (short) -1);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 100 + "'", int12 == 100);
    }

    @Test
    public void test08892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08892");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        long long17 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) (byte) 1, 54L, (-1), (int) (short) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            byte byte26 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, (int) (short) -16, (byte) 100, (int) (short) 0, (int) '1');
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
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 54L + "'", long17 == 54L);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'd' + "'", char18 == 'd');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'b' + "'", char20 == 'b');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + 'd' + "'", char21 == 'd');
    }

    @Test
    public void test08893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08893");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h230000000000f", 0, 23, (int) (short) 257, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08894");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('0');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        byte byte7 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, 13, (byte) -16, (int) (short) 257, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int12 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray1, (int) (byte) -1, 48, (int) (short) 257, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '0' + "'", char2 == '0');
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) -16 + "'", byte7 == (byte) -16);
    }

    @Test
    public void test08895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08895");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) (-1), 12, intArray8, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) (short) 10, (long) 32, (int) (byte) -1, 51);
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
    public void test08896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08896");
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
            byte[] byteArray33 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -16, 12, byteArray30, (int) 'a', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
    public void test08897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08897");
        byte[] byteArray1 = new byte[] { (byte) -1 };
        long long6 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray1, 35, 0L, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray1, 6, 54, (int) (short) 1, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -1 });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
    }

    @Test
    public void test08898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08898");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        long long37 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray29, (int) '5', (long) 5, 0, 0);
        char char38 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29);
        char char40 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            char char42 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 54 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 5L + "'", long37 == 5L);
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '2' + "'", char38 == '2');
        org.junit.Assert.assertTrue("'" + char40 + "' != '" + '1' + "'", char40 == '1');
    }

    @Test
    public void test08899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08899");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -1, (int) 'c', "h5000000000000000000", (int) (byte) 10, (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08900");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = new byte[] {};
        short short6 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray1, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray1, 0, 2, (int) ' ', 52);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, 4, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID16 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray14, (int) 'd');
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
    public void test08901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08901");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray8, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray8, 10, 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray22, 100, (int) (short) 0);
        short short30 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray25, 4, (short) 0, 5, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int35 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray25, 4, 53, 99, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + short30 + "' != '" + (short) 0 + "'", short30 == (short) 0);
    }

    @Test
    public void test08902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08902");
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
        char char38 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            char char40 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 12 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '0' + "'", char38 == '0');
    }

    @Test
    public void test08903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08903");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray5, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        long long15 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray9, (int) (short) 100, 97L, (int) ' ', (int) (byte) -1);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.longToBinary((long) 10, (int) (byte) 100, booleanArray9, 53, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '4' + "'", char6 == '4');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '4' + "'", char10 == '4');
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 97L + "'", long15 == 97L);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
    }

    @Test
    public void test08904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08904");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(257, (int) 'c', "h0000000000", (-1), (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08905");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 100, 100, "00000000000", (int) (short) 23, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08906");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        long long36 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray31, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        byte[] byteArray39 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 0, 97, byteArray31, 97, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray42 = org.apache.commons.lang3.Conversion.intToByteArray(32, 98, byteArray31, (int) 'a', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 100L + "'", long36 == 100L);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08907");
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
            short short57 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray52, 2, (short) (byte) 1, (int) (short) -1, 11);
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
    public void test08908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08908");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h500000000000", (int) '8', 51L, 1, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 56 out of bounds for length 13");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08909");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray3, 97, 0);
        long long11 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) (byte) 0, 97L, (int) '8', (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 2);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            short short20 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, 4, (short) 257, (int) (short) 1, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 4 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 97L + "'", long11 == 97L);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '2' + "'", char13 == '2');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '5' + "'", char14 == '5');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'a' + "'", char15 == 'a');
    }

    @Test
    public void test08910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08910");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray5, 0, (int) (short) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, (int) (short) 10, 0L, 52, (int) (byte) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray5, (int) '#', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID23 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray5, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 0L + "'", long18 == 0L);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08911");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        long long28 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, 52, 54307L, (int) '8', 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, (int) '8', booleanArray8, 50, (int) (short) 0);
        long long38 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray33, 0, (long) 10487362, (int) (short) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short43 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray33, (int) (short) 0, (short) (byte) -1, (int) (byte) -16, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 54307L + "'", long28 == 54307L);
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 10487362L + "'", long38 == 10487362L);
    }

    @Test
    public void test08912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08912");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("3", (int) 'a', (byte) 10, 13, 54);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08913");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('3');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.intToBinary(0, 5, booleanArray3, (int) (byte) -16, (int) (short) -1);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        java.lang.Class<?> wildcardClass8 = booleanArray6.getClass();
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, false, false });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + '3' + "'", char7 == '3');
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test08914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08914");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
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
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '2' + "'", char30 == '2');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
    }

    @Test
    public void test08915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08915");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("300001", 12, (byte) 1, (int) (byte) -1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08916");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.longToBinary(4L, 1, booleanArray8, 98, (int) (byte) -16);
        int int23 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray18, (int) '#', 53, (int) 'c', 0);
        java.lang.Class<?> wildcardClass24 = booleanArray18.getClass();
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + 'b' + "'", char14 == 'b');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'b' + "'", char15 == 'b');
        org.junit.Assert.assertNotNull(booleanArray18);
        assertBooleanArrayEquals(booleanArray18, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 53 + "'", int23 == 53);
        org.junit.Assert.assertNotNull(wildcardClass24);
    }

    @Test
    public void test08917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08917");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("00000000000000", (int) '8', (short) (byte) 100, (int) (short) -1, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08918");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) 'b', 0, "h230000000000f", (int) (byte) 23, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08919");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, 5);
        long long24 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray12, 98, (int) (byte) 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27, 0);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, 3, booleanArray27, (int) (short) 0, (int) (byte) 1);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray27);
        short short38 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray27, 8, (short) 1, 257, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray41 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 23, booleanArray27, 10487362, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '0' + "'", char19 == '0');
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 100L + "'", long24 == 100L);
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { true, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + 'c' + "'", char33 == 'c');
        org.junit.Assert.assertTrue("'" + short38 + "' != '" + (short) 1 + "'", short38 == (short) 1);
    }

    @Test
    public void test08920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08920");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h2300000000000", 32, (short) 10, 3, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08921");
        java.util.UUID uUID2 = null;
        java.util.UUID uUID3 = null;
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID3, byteArray6, (int) ' ', (int) (byte) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray6, 12, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray(11, 0, byteArray6, 0, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
    }

    @Test
    public void test08922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08922");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 52, 51, "000000ffffffffff", (int) (byte) 23, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08923");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray7, (-1), (int) (short) 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray7, 1, (int) (byte) 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7, (int) (byte) 1);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, (int) (byte) -16, booleanArray7, (int) '6', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray7, 3, 0, (int) (byte) 100, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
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
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '1' + "'", char16 == '1');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { false, true, false, false });
    }

    @Test
    public void test08924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08924");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray12, (int) (short) 100, 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray15, 0, (long) (short) 1, 0, 1);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) (short) -1, (int) (short) 23, (int) (byte) 23, (int) '6');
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
    }

    @Test
    public void test08925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08925");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        byte byte30 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) (byte) 0, (byte) 1, 51, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 13 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + byte30 + "' != '" + (byte) 1 + "'", byte30 == (byte) 1);
    }

    @Test
    public void test08926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08926");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray3, 0, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7, (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=23");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '2' + "'", char8 == '2');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '4' + "'", char9 == '4');
    }

    @Test
    public void test08927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08927");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -16, (int) '4', "8c004100000", 12, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08928");
        short[] shortArray6 = new short[] { (byte) -1, (byte) -16, (short) -1, (short) -1, (short) -16, (byte) 100 };
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, (int) (byte) 1, 48, 2, (int) (short) 0);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) -16, (short) -1, (short) -1, (short) -16, (short) 100 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 48 + "'", int11 == 48);
    }

    @Test
    public void test08929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08929");
        byte[] byteArray8 = new byte[] {};
        byte[] byteArray11 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray8, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray11, (-1), (int) (byte) 0);
        short short19 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray14, (int) '6', (short) 100, 8, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray(23, 53, byteArray14, 48, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray(51, 98, byteArray14, 98, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertTrue("'" + short19 + "' != '" + (short) 100 + "'", short19 == (short) 100);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
    }

    @Test
    public void test08930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08930");
        byte[] byteArray0 = new byte[] {};
        short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (byte) 1, (short) 0, 0, 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 0, (long) '#', (int) '0', (int) '4');
        short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) 'a', (short) (byte) -16, (int) (byte) -16, (int) (byte) 0);
        java.lang.Class<?> wildcardClass21 = byteArray0.getClass();
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) 0 + "'", short10 == (short) 0);
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 35L + "'", long15 == 35L);
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) -16 + "'", short20 == (short) -16);
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test08931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08931");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        byte[] byteArray8 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray5, (int) (short) -1, (int) (byte) 0);
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, 0, (short) 10, (int) '4', (int) ' ');
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) -1, (int) (short) 10, byteArray8, (int) (short) 257, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray8, 10487362, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) 10 + "'", short13 == (short) 10);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
    }

    @Test
    public void test08932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08932");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'a', (int) (byte) 10, byteArray31, 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 1, (int) ' ', byteArray34, 0, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
    public void test08933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08933");
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray9);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.longToBinary((long) 5, (int) '6', booleanArray9, 0, (int) (short) 1);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray9);
        boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) '2', booleanArray9, 11, 0);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary((long) '#', 4, booleanArray20, (int) (short) -1, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (short) 100, booleanArray20, (int) (short) 0, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, true });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'd' + "'", char10 == 'd');
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + 'b' + "'", char11 == 'b');
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'd' + "'", char12 == 'd');
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { false, true, false, true });
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '5' + "'", char16 == '5');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'a' + "'", char17 == 'a');
        org.junit.Assert.assertNotNull(booleanArray20);
        assertBooleanArrayEquals(booleanArray20, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, true });
    }

    @Test
    public void test08934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08934");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("ff", (int) '0', (-16), (int) (byte) 10, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08935");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("3", 0, (byte) 10, (-16), 2);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 1 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08936");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h500000000000", 1, (byte) -16, (int) '3', 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08937");
        int[] intArray15 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray15, 11, (int) (byte) 0);
        int[] intArray26 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray15, 100, 0);
        int[] intArray29 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', 52, intArray15, 10487362, 0);
        long long34 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, 0, (long) '1', 4, (int) (byte) 1);
        int[] intArray37 = org.apache.commons.lang3.Conversion.longToIntArray((long) 3, (int) (byte) 1, intArray15, (int) '5', (int) (short) -1);
        int[] intArray40 = org.apache.commons.lang3.Conversion.longToIntArray((long) 8, (int) '0', intArray37, 53, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long45 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray40, (int) '#', 5L, 98, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 0L + "'", long20 == 0L);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray26);
        org.junit.Assert.assertArrayEquals(intArray26, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray29);
        org.junit.Assert.assertArrayEquals(intArray29, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 1553L + "'", long34 == 1553L);
        org.junit.Assert.assertNotNull(intArray37);
        org.junit.Assert.assertArrayEquals(intArray37, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray40);
        org.junit.Assert.assertArrayEquals(intArray40, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test08938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08938");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 100, 97, "230000000000", 0, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08939");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("00000000000000", (int) (byte) 10, (int) (short) 23, 23, 51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08940");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, (int) 'd', "h500000000000", (int) '6', (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08941");
        int[] intArray7 = new int[] { (short) 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray7, (-1), (int) (short) -1);
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray7, (int) '8', 0);
        long long28 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) '3', 49L, (int) (short) 10, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray31 = org.apache.commons.lang3.Conversion.longToIntArray((long) 56, 5, intArray7, 13, (int) 'c');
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 49L + "'", long28 == 49L);
    }

    @Test
    public void test08942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08942");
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
        char char41 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray34);
        char char42 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        // The following exception was thrown during execution in test generation
        try {
            char char44 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray34, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 52 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertNotNull(booleanArray40);
        assertBooleanArrayEquals(booleanArray40, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '0' + "'", char41 == '0');
        org.junit.Assert.assertTrue("'" + char42 + "' != '" + '2' + "'", char42 == '2');
    }

    @Test
    public void test08943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08943");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) (short) -1, byteArray28, 8, 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.longToByteArray((long) 13, (int) (byte) 0, byteArray31, 13, 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray(24L, (int) '0', byteArray31, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID39 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray31, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
    public void test08944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08944");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray21, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray((long) 53, 49, byteArray24, 32, (int) (byte) 0);
        int int32 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray24, 0, 4, (int) 'c', (int) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -16, 11, byteArray24, 0, 23);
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
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 4 + "'", int32 == 4);
    }

    @Test
    public void test08945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08945");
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
            long long41 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray36, (int) 'a', (long) 23, (int) ' ', (int) 'a');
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
    public void test08946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08946");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000000000000", 52, (int) '6', 0, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 52 out of bounds for length 20");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08947");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("c", (int) (byte) 100, (long) '8', 8, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08948");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray31, (-1), (int) (byte) 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray31);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 50, booleanArray31, 50, (int) (byte) 1);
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
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
    }

    @Test
    public void test08949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08949");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray5, 0, (int) (short) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, (int) (short) 10, 0L, 52, (int) (byte) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray5, (int) '#', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long26 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, (int) '6', (-536788991L), 52, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 0L + "'", long18 == 0L);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test08950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08950");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("00000000000", 0, 32, (int) '#', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08951");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('d');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (short) 10, booleanArray3, (int) (byte) -1, 0);
        char char7 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
    }

    @Test
    public void test08952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08952");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray13, 52, (long) 10, (int) '4', 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 257, 5, shortArray13, 13, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray13, 2, (int) (short) -16, 12, 49);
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
    }

    @Test
    public void test08953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08953");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("", (int) '8', (short) 10, 97, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08954");
        short[] shortArray2 = new short[] {};
        int int7 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray2, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray10 = org.apache.commons.lang3.Conversion.intToShortArray((int) '5', (int) 'c', shortArray2, (int) '6', (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            long long15 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray2, (int) (byte) 10, 54304L, 0, (int) 'a');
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
    public void test08955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08955");
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 1, 257, byteArray2, 49, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08956");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray21, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray(100, 50, byteArray24, (int) 'a', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray((long) 99, 49, byteArray24, (int) (byte) 0, 0);
        short short35 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray30, (int) '0', (short) (byte) -1, 2, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID37 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray30, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
    public void test08957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08957");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 8, byteArray4, 50, (int) (byte) -1);
        long long25 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray20, 2, (long) '0', (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long30 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray20, (int) (short) 100, 257L, (int) (short) 23, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + long25 + "' != '" + 48L + "'", long25 == 48L);
    }

    @Test
    public void test08958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08958");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        short short29 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, (int) '2', (short) 0, 99, (int) (short) 0);
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '4' + "'", char22 == '4');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '4' + "'", char24 == '4');
        org.junit.Assert.assertTrue("'" + short29 + "' != '" + (short) 0 + "'", short29 == (short) 0);
    }

    @Test
    public void test08959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08959");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000000000000", 3, (byte) 100, 54, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08960");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 2);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3, (int) (byte) 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '1' + "'", char9 == '1');
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + '4' + "'", char11 == '4');
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '4' + "'", char12 == '4');
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '4' + "'", char13 == '4');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '2' + "'", char15 == '2');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
    }

    @Test
    public void test08961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08961");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(32, (int) (byte) 0, "00000000000000", (-1), 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08962");
        java.util.UUID uUID0 = null;
        byte[] byteArray9 = new byte[] {};
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short19 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray9, 52, (int) (byte) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray22, 0, (int) (short) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray(100, 50, byteArray25, (int) 'a', 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) -1, (int) (short) 10, byteArray28, (int) (byte) 0, (int) (byte) 0);
        int int36 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray28, (int) (short) 0, 1, 257, (int) '8');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray39 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray28, (int) (byte) 100, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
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
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 1 + "'", int36 == 1);
    }

    @Test
    public void test08963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08963");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray26, (int) ' ', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) '1', 35, byteArray29, (int) '5', 0);
        short short37 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray29, (int) 'a', (short) (byte) 0, 3, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short42 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray29, 5, (short) 0, (int) (short) -1, 8);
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
        org.junit.Assert.assertTrue("'" + short37 + "' != '" + (short) 0 + "'", short37 == (short) 0);
    }

    @Test
    public void test08964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08964");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray16, (int) '2', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 1, byteArray19, (int) '4', 0);
        short short27 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray19, 11, (short) 10, 56, (int) (short) 0);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + short27 + "' != '" + (short) 10 + "'", short27 == (short) 10);
    }

    @Test
    public void test08965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08965");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '2' + "'", char22 == '2');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '1' + "'", char27 == '1');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '2' + "'", char28 == '2');
    }

    @Test
    public void test08966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08966");
        java.util.UUID uUID0 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray21, (int) 'a', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray27, (int) ' ', 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 54, byteArray30, (int) (byte) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray33, (-1), (int) (byte) -1);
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
    public void test08967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08967");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("00000000000000", 8, (byte) 1, (int) (short) 100, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08968");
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
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray30, (int) (byte) 0);
        java.lang.Class<?> wildcardClass36 = booleanArray30.getClass();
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
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertNotNull(wildcardClass36);
    }

    @Test
    public void test08969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08969");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray5, 52, (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) ' ', (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, 97, byteArray21, (int) '5', 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID26 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray24, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
    }

    @Test
    public void test08970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08970");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray12, 0, (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.longToBinary((long) 4, 97, booleanArray32, (int) 'c', 53);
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '8' + "'", char35 == '8');
    }

    @Test
    public void test08971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08971");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray14, (int) 'b', (int) (byte) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.intToBinary(10, 10, booleanArray14, 0, (int) (short) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray27);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, 12, booleanArray27, 2, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.intToBinary(1, (int) (short) 100, booleanArray31, (-16), (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08972");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID5 = null;
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID5, byteArray8, (int) '1', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 0, byteArray21, 13, (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray((long) '0', 0, byteArray24, (int) (short) 0, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray24, 51, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 48, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 48, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 48, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 48, (byte) 0 });
    }

    @Test
    public void test08973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08973");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray(1, (int) (short) 0, shortArray14, (int) (byte) 1, (int) (short) -1);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, 53, shortArray25, 49, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray(98L, 4, shortArray28, 13, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 1L + "'", long22 == 1L);
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test08974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08974");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) ' ', 4, "c", (int) '5', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 53 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08975");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(2, 100, "h2300000000000d0000000", 32, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08976");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, (int) '0', 23, 0, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08977");
        short[] shortArray8 = new short[] { (byte) -1, (byte) 10 };
        long long13 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.longToShortArray(53L, (int) (byte) 10, shortArray8, 100, (int) (short) 0);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.longToShortArray((long) (short) 100, 0, shortArray8, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray22 = org.apache.commons.lang3.Conversion.longToShortArray((long) (short) 0, (int) (short) 23, shortArray8, 52, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 1L + "'", long13 == 1L);
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) -1, (short) 10 });
    }

    @Test
    public void test08978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08978");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray7, 0, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray7, 2, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, (int) 'c', booleanArray14, 8, (int) (short) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false });
    }

    @Test
    public void test08979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08979");
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray9, (int) (byte) 100, 0);
        boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 48, booleanArray9, (int) (byte) 0, (int) (byte) 0);
        long long21 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray9, (int) 'd', 8L, 0, 0);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 257, 8, booleanArray9, 10, 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray9);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.shortToBinary((short) -16, (int) 'b', booleanArray9, (int) '3', 51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray16);
        assertBooleanArrayEquals(booleanArray16, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + long21 + "' != '" + 8L + "'", long21 == 8L);
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + 'd' + "'", char25 == 'd');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + 'b' + "'", char26 == 'b');
    }

    @Test
    public void test08980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08980");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            long long33 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, 4, (-16L), (int) 'd', (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '0' + "'", char23 == '0');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '2' + "'", char25 == '2');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '4' + "'", char26 == '4');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '2' + "'", char28 == '2');
    }

    @Test
    public void test08981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08981");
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
        char char37 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray30);
        char char38 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray30);
        char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray30);
        char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray30, 4);
        // The following exception was thrown during execution in test generation
        try {
            char char43 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray30, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + byte36 + "' != '" + (byte) 0 + "'", byte36 == (byte) 0);
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '0' + "'", char37 == '0');
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '2' + "'", char38 == '2');
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '4' + "'", char39 == '4');
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '0' + "'", char41 == '0');
    }

    @Test
    public void test08982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08982");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray12, (int) '6', (short) 100, 8, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(23, 53, byteArray12, 48, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID22 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray20, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertTrue("'" + short17 + "' != '" + (short) 100 + "'", short17 == (short) 100);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
    }

    @Test
    public void test08983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08983");
        java.util.UUID uUID2 = null;
        java.util.UUID uUID9 = null;
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int22 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID9, byteArray12, (int) '1', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray12, (int) '2', 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray12, 0, 2);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.intToByteArray((int) '4', (-1), byteArray12, (int) '1', (int) (byte) -1);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray34, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray40 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -16, 53, byteArray37, (int) (byte) 23, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 0, (byte) 0 });
    }

    @Test
    public void test08984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08984");
        short[] shortArray2 = new short[] {};
        int int7 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray2, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray10 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray2, (int) (short) 1, (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, (int) (short) -1, (-1), (int) (byte) -1, (-1));
        // The following exception was thrown during execution in test generation
        try {
            long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 99, (long) 50, (int) (short) -1, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 99 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] {});
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
    }

    @Test
    public void test08985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08985");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray3, 97, 0);
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 97, (byte) 100, (int) (short) 257, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 100 + "'", byte11 == (byte) 100);
    }

    @Test
    public void test08986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08986");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h230000000000f", 23, (short) (byte) 0, 1, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08987");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h230000000000f", 56, (long) 54, (int) 'd', (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08988");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("8c004100000", (int) '0', (long) 52, 54, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08989");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        byte byte27 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) (byte) 100, (byte) 10, (int) (short) 0, 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            byte byte33 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) (short) 257, (byte) -16, (int) (byte) -1, 54);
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
        org.junit.Assert.assertTrue("'" + byte27 + "' != '" + (byte) 10 + "'", byte27 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
    }

    @Test
    public void test08990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08990");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h2300000000000d0000000", (int) '0', 48L, 12, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 48 out of bounds for length 22");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08991");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 257, 32, "00000000000", (int) (short) 100, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08992");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray13, 52, (long) 10, (int) '4', 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 257, 5, shortArray13, 13, (int) (short) -1);
        long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray13, 99, (long) (byte) 1, 53, (-16));
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 10L + "'", long18 == 10L);
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 1L + "'", long26 == 1L);
    }

    @Test
    public void test08993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08993");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray21, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray(100, 50, byteArray24, (int) 'a', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) -1, 1, byteArray24, 32, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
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
    }

    @Test
    public void test08994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08994");
        boolean[] booleanArray16 = new boolean[] { false, true, false, false, false, false };
        byte byte21 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray16, 1, (byte) 1, 5, 0);
        int int26 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray16, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray16);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray16, (int) '1', 0);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray16, 52, (int) (byte) -1);
        boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray33, (int) (short) 100, 0);
        char char37 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray36);
        char char38 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray36);
        char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray36);
        boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.longToBinary((long) '0', (int) '5', booleanArray36, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray45 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) '6', booleanArray36, (int) (short) 257, (int) (byte) 23);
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
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '0' + "'", char37 == '0');
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '4' + "'", char38 == '4');
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '2' + "'", char39 == '2');
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08995");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("", 97, 8L, 49, (-1));
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 8L + "'", long5 == 8L);
    }

    @Test
    public void test08996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08996");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14, (int) (byte) 1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', (int) '8', booleanArray14, (int) 'b', (int) (short) 0);
        boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 11, booleanArray34, (int) (short) 0, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.shortToBinary((short) 23, 99, booleanArray37, (int) (short) 257, 51);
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
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '8' + "'", char31 == '8');
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray37);
        assertBooleanArrayEquals(booleanArray37, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test08997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08997");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray18, (int) 'b', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray(1, 4, byteArray24, (int) (byte) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID29 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray24, (-16));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -16 out of bounds for length 2");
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
    public void test08998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08998");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID7 = null;
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID7, byteArray10, (int) '1', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray10, (int) '2', 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 257, 97, byteArray26, (int) (short) 100, 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.intToByteArray((int) '3', (int) (short) 1, byteArray29, (int) '0', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray32, 11, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test08999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test08999");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] { (byte) 10, (byte) 0 };
        int int8 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray3, (int) '1', 0);
        java.lang.Class<?> wildcardClass17 = byteArray16.getClass();
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test09000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest17.test09000");
        short[] shortArray7 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long12 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 52, (long) (short) 1, 11, (int) (short) -1);
        long long17 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 99, 6L, 5, 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'b', 35, shortArray7, 54, (int) (byte) -1);
        java.lang.Class<?> wildcardClass21 = shortArray20.getClass();
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 1L + "'", long12 == 1L);
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 6L + "'", long17 == 6L);
        org.junit.Assert.assertNotNull(shortArray20);
        org.junit.Assert.assertArrayEquals(shortArray20, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertNotNull(wildcardClass21);
    }
}

