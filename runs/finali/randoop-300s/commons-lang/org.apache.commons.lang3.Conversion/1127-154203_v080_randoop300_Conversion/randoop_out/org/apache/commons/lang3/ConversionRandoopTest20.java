package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ConversionRandoopTest20 {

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
    public void test10001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10001");
        java.util.UUID uUID2 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray21, (int) 'a', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray27, 13, (int) (short) -1);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray27, (int) (byte) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.longToByteArray((long) 53, (int) (byte) -16, byteArray27, (int) (byte) 10, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test10002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10002");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("230000000000", (-16), (byte) 23, (int) (byte) 0, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10003");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("", 23, (short) -16, (int) (byte) -16, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10004");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 5);
        short short22 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray10, (int) (short) 1, (short) 1, 8, (int) (byte) 1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, (-1), booleanArray10, 32, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, 97, booleanArray27, (int) (short) 23, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '0' + "'", char17 == '0');
        org.junit.Assert.assertTrue("'" + short22 + "' != '" + (short) 257 + "'", short22 == (short) 257);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10005");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, (int) '2', intArray11, (int) (byte) -1, (int) (byte) -1);
        long long27 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray22, (int) '4', (long) (short) -1, 11, (int) (short) 0);
        int[] intArray30 = org.apache.commons.lang3.Conversion.longToIntArray(54304L, 12, intArray22, 13, (-1));
        // The following exception was thrown during execution in test generation
        try {
            long long35 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray22, (int) 'd', 56L, 100, (int) '2');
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
        org.junit.Assert.assertTrue("'" + long27 + "' != '" + (-1L) + "'", long27 == (-1L));
        org.junit.Assert.assertNotNull(intArray30);
        org.junit.Assert.assertArrayEquals(intArray30, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test10006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10006");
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
            int[] intArray41 = org.apache.commons.lang3.Conversion.longToIntArray((long) 35, 49, intArray38, 8, 56);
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
    public void test10007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10007");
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
        char char39 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 1, (int) (short) -1, booleanArray32, (int) '4', (int) (byte) 0);
        char char43 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray42);
        // The following exception was thrown during execution in test generation
        try {
            char char45 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray42, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=53");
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
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '0' + "'", char39 == '0');
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char43 + "' != '" + '0' + "'", char43 == '0');
    }

    @Test
    public void test10008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10008");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray10, 0, (int) (short) 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            short short37 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray10, 0, (short) 0, 5, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '4' + "'", char32 == '4');
    }

    @Test
    public void test10009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10009");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 6, 35, "", (int) (byte) 0, (-16));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test10010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10010");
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
        char char39 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32, 0);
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
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '0' + "'", char39 == '0');
    }

    @Test
    public void test10011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10011");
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
        char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray40);
        char char42 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray40);
        // The following exception was thrown during execution in test generation
        try {
            byte byte47 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray40, (int) '1', (byte) 1, (int) 'a', (int) (short) -16);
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
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertNotNull(booleanArray40);
        assertBooleanArrayEquals(booleanArray40, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '2' + "'", char41 == '2');
        org.junit.Assert.assertTrue("'" + char42 + "' != '" + '2' + "'", char42 == '2');
    }

    @Test
    public void test10012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10012");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(0L, 11, "000000ffffffffff", 48, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "000000ffffffffff" + "'", str5, "000000ffffffffff");
    }

    @Test
    public void test10013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10013");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 48, booleanArray7, (int) (byte) 0, (int) (byte) 0);
        long long19 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray7, (int) 'd', 8L, 0, 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) 'b', booleanArray7, 1, (int) (byte) 100);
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
        org.junit.Assert.assertTrue("'" + long19 + "' != '" + 8L + "'", long19 == 8L);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + 'd' + "'", char21 == 'd');
    }

    @Test
    public void test10014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10014");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(23L, 98, "300001", (int) (byte) 1, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10015");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray5, 0, (int) (short) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray13, (int) (short) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short21 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray13, (int) 'a', (short) 23, 100, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10016");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) (byte) 1, (byte) 23, (int) (byte) 1, 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 23 + "'", byte5 == (byte) 23);
    }

    @Test
    public void test10017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10017");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 2, 51, "300001", (int) '8', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10018");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14, (int) (byte) 1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', (int) '8', booleanArray14, (int) 'b', (int) (short) 0);
        byte byte39 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, (int) 'd', (byte) 0, (int) (short) 10, (int) (byte) 0);
        boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 1, (int) (byte) -1, booleanArray14, 50, 0);
        boolean[] booleanArray45 = org.apache.commons.lang3.Conversion.intToBinary((int) ' ', 5, booleanArray42, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int50 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray42, 51, (int) (byte) -1, (int) (short) 10, 8);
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
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '8' + "'", char31 == '8');
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte39 + "' != '" + (byte) 0 + "'", byte39 == (byte) 0);
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray45);
        assertBooleanArrayEquals(booleanArray45, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10019");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        long long11 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray5, (int) 'd', 100L, 0, 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray5, 0, 0);
        short short20 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray15, 32, (short) (byte) 100, 10487362, (int) (byte) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray15);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 23, 0, booleanArray15, (int) (byte) 0, (int) (byte) 23);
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
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) 100 + "'", short20 == (short) 100);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + 'b' + "'", char21 == 'b');
    }

    @Test
    public void test10020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10020");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray5, (int) (byte) 0, (int) (byte) -1);
        int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray((long) 32, 10, intArray13, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 48, 17L, 4, 35);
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
    public void test10021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10021");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, (int) (short) 100, (long) '#', (int) (byte) -1, (int) (short) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 10, 11, byteArray6, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray(23, (int) (byte) 1, byteArray6, 49, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
    public void test10022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10022");
        short[] shortArray10 = new short[] {};
        int int15 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray10, (int) (short) 1, (int) (byte) 0);
        int int23 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray18, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray26 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray18, 4, (int) (byte) -1);
        short[] shortArray29 = org.apache.commons.lang3.Conversion.intToShortArray(100, (int) '#', shortArray26, (int) '8', (-1));
        int int34 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray26, 98, 5, 32, (-1));
        short[] shortArray37 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 11, shortArray26, 52, (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray40 = org.apache.commons.lang3.Conversion.intToShortArray(0, 0, shortArray26, 3, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 100 + "'", int15 == 100);
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] {});
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 100 + "'", int23 == 100);
        org.junit.Assert.assertNotNull(shortArray26);
        org.junit.Assert.assertArrayEquals(shortArray26, new short[] {});
        org.junit.Assert.assertNotNull(shortArray29);
        org.junit.Assert.assertArrayEquals(shortArray29, new short[] {});
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 5 + "'", int34 == 5);
        org.junit.Assert.assertNotNull(shortArray37);
        org.junit.Assert.assertArrayEquals(shortArray37, new short[] {});
    }

    @Test
    public void test10023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10023");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        char char32 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.intToBinary(2, (int) (short) 10, booleanArray14, 6, 0);
        boolean[] booleanArray41 = org.apache.commons.lang3.Conversion.longToBinary((-536788991L), (-16), booleanArray14, 51, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte46 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, (int) 'a', (byte) 100, (int) ' ', (int) '2');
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
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '0' + "'", char32 == '0');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '2' + "'", char34 == '2');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertNotNull(booleanArray38);
        assertBooleanArrayEquals(booleanArray38, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray41);
        assertBooleanArrayEquals(booleanArray41, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10024");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        short short18 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, (int) (short) 1, (short) 1, 8, (int) (byte) 1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + short18 + "' != '" + (short) 257 + "'", short18 == (short) 257);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
    }

    @Test
    public void test10025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10025");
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
            long long60 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray55, 54, (long) 'd', 4, 35);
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
    public void test10026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10026");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '4', booleanArray10, (int) '4', (int) (byte) -16);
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
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '0' + "'", char25 == '0');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '0' + "'", char27 == '0');
    }

    @Test
    public void test10027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10027");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("00200000000", (int) (byte) -1, (byte) 0, (int) (byte) 100, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10028");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        short short34 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray12, (int) '0', (short) (byte) -1, 35, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char36 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 1, booleanArray12, 0, (int) (byte) -1);
        char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray39, (int) (byte) 1);
        boolean[] booleanArray44 = org.apache.commons.lang3.Conversion.longToBinary((long) 49, 32, booleanArray39, (int) (byte) 1, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            byte byte49 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray44, 52, (byte) -16, 0, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, false, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, false, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '2' + "'", char29 == '2');
        org.junit.Assert.assertTrue("'" + short34 + "' != '" + (short) -1 + "'", short34 == (short) -1);
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
        org.junit.Assert.assertNotNull(booleanArray39);
        assertBooleanArrayEquals(booleanArray39, new boolean[] { false, false, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '8' + "'", char41 == '8');
        org.junit.Assert.assertNotNull(booleanArray44);
        assertBooleanArrayEquals(booleanArray44, new boolean[] { false, false, false, false, false, false });
    }

    @Test
    public void test10029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10029");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray22, (int) 'b', 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray(1, 4, byteArray28, (int) (byte) 0, 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 1, (int) (short) 1, byteArray28, (int) '4', 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.intToByteArray(2, (int) (short) 10, byteArray34, (int) (short) 257, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID39 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray34, 35);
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
    public void test10030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10030");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) 50, (int) '4', shortArray12, (int) '0', (int) (short) 0);
        long long28 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 257, (long) (byte) -16, 5, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray(100, (int) '4', shortArray12, 32, (int) '5');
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + (-16L) + "'", long28 == (-16L));
    }

    @Test
    public void test10031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10031");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray5, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        long long15 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray9, (int) (short) 100, 97L, (int) ' ', (int) (byte) -1);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -1, 99, booleanArray9, (int) '4', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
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
    public void test10032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10032");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 53, (int) ' ', "00000000000", 5, 3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "00000000000" + "'", str5, "00000000000");
    }

    @Test
    public void test10033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10033");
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
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            char char38 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (-16));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -13 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '2' + "'", char32 == '2');
        org.junit.Assert.assertNotNull(booleanArray35);
        assertBooleanArrayEquals(booleanArray35, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '2' + "'", char36 == '2');
    }

    @Test
    public void test10034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10034");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] {};
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray7, 52, (int) (byte) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) ' ', (int) (byte) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, 97, byteArray23, (int) '5', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) -16, byteArray23, 35, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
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
    public void test10035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10035");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 8, byteArray6, 50, (int) (byte) -1);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray((long) 100, 10, byteArray6, 100, (int) (byte) 0);
        short short30 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, 257, (short) -1, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID32 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray6, (int) 'c');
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
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertTrue("'" + short30 + "' != '" + (short) -1 + "'", short30 == (short) -1);
    }

    @Test
    public void test10036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10036");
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
            short short40 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray35, 13, (short) (byte) 1, 6, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test10037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10037");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'a', (int) (byte) 10, byteArray31, 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 10, (int) ' ', byteArray31, 99, (int) '8');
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
    public void test10038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10038");
        byte[] byteArray5 = new byte[] { (byte) -1 };
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (-1), (short) (byte) 0, 100, 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.longToByteArray(35L, (int) (byte) 0, byteArray5, 54, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(2L, 49, byteArray5, (-1), 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) -1 });
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) 0 + "'", short10 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -1 });
    }

    @Test
    public void test10039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10039");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        long long25 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 1, (long) (byte) -16, 53, 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 0, 53, shortArray12, 32, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'c', 13, shortArray28, 54, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 1L + "'", long20 == 1L);
        org.junit.Assert.assertTrue("'" + long25 + "' != '" + (-16L) + "'", long25 == (-16L));
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10040");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((-1), (int) (byte) 10, "ff", (int) (short) 0, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10041");
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 1, (int) '8', byteArray2, (int) 'b', (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10042");
        java.util.UUID uUID0 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray9, 0, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray9, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 32, byteArray9, (int) (byte) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray9, (int) (byte) 0, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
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
    public void test10043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10043");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        short short14 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray5, (int) '8', (short) 1, (int) '4', 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5, 0);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, (int) (short) -1, booleanArray5, 97, (-1));
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 1 + "'", short14 == (short) 1);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
    }

    @Test
    public void test10044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10044");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('0');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) (short) 23, booleanArray3, (int) '#', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '0' + "'", char4 == '0');
    }

    @Test
    public void test10045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10045");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray10, 10, (int) (short) -1);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 13, booleanArray10, 8, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte34 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, (int) '8', (byte) 23, 32, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10046");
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
            char char35 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32, (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 23 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
    }

    @Test
    public void test10047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10047");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray18, (int) 'b', 0);
        long long29 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray24, (int) (byte) 0, (long) 1, (int) '2', (int) (short) -1);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) 'c', byteArray24, 0, (int) (byte) 0);
        java.lang.Class<?> wildcardClass33 = byteArray24.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass33);
    }

    @Test
    public void test10048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10048");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 1, (int) (short) 100, "300001", 51, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10049");
        int[] intArray7 = new int[] { (short) 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray7, (int) (byte) 0, (int) (byte) -1);
        int[] intArray18 = org.apache.commons.lang3.Conversion.longToIntArray(0L, 0, intArray15, (int) '4', (int) (short) -1);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray(54L, (int) (byte) -1, intArray15, (int) (byte) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long26 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, 12, 48L, (int) '8', (int) '0');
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
    public void test10050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10050");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray5, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -1, 51, booleanArray9, 48, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '4' + "'", char6 == '4');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '4' + "'", char10 == '4');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { false, true, false, false });
    }

    @Test
    public void test10051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10051");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h500000000000", (int) (short) 100, (int) '2', (int) (short) 1, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 100 out of bounds for length 13");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10052");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('4');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, (int) (byte) 0);
        char char5 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '4' + "'", char5 == '4');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + '2' + "'", char7 == '2');
    }

    @Test
    public void test10053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10053");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("", 13, (short) -1, (int) (short) 10, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10054");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("", (int) '5', (short) -1, (int) (short) 257, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10055");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 257, 6, "000000ffffffffff", (int) (short) 10, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10056");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray12, (int) 'b', (int) (byte) 0);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, (int) '6', booleanArray12, 0, (int) (byte) 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.intToBinary(1, (int) (short) -1, booleanArray12, 100, (int) (byte) 0);
        long long32 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray27, 3, 10487362L, 54, (int) (byte) -1);
        byte byte37 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray27, 5, (byte) 23, (int) (byte) 0, (int) (short) 1);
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
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 10487362L + "'", long32 == 10487362L);
        org.junit.Assert.assertTrue("'" + byte37 + "' != '" + (byte) 22 + "'", byte37 == (byte) 22);
    }

    @Test
    public void test10057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10057");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 1, (int) (byte) 23, "23000000000", 0, (-1));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "23000000000" + "'", str5, "23000000000");
    }

    @Test
    public void test10058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10058");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(13L, (int) 'b', "00000000000", (int) (byte) -16, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10059");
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
            boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.intToBinary((int) 'd', 4, booleanArray10, 98, 100);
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
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '4' + "'", char24 == '4');
    }

    @Test
    public void test10060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10060");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h500000000000", (int) '3', 50L, 0, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 51 out of bounds for length 13");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10061");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long27 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray4, 10, (int) (short) 0);
        short short35 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray30, (int) (byte) 0, (short) (byte) -1, (int) (byte) 23, (int) (byte) 100);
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
        org.junit.Assert.assertTrue("'" + short35 + "' != '" + (short) -1 + "'", short35 == (short) -1);
    }

    @Test
    public void test10062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10062");
        java.util.UUID uUID2 = null;
        byte[] byteArray3 = new byte[] {};
        short short8 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, 0, 2, (int) ' ', 52);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray3, 4, 0);
        short short21 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (byte) 0, (short) 1, (int) 'a', (int) 'b');
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray(100, 48, byteArray3, (int) '2', (int) (short) 0);
        long long29 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray3, (int) (byte) -16, (long) (byte) 1, (int) '#', (-1));
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) -1 + "'", short8 == (short) -1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 2 + "'", int13 == 2);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertTrue("'" + short21 + "' != '" + (short) 1 + "'", short21 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertTrue("'" + long29 + "' != '" + 1L + "'", long29 == 1L);
    }

    @Test
    public void test10063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10063");
        int[] intArray13 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray13, 11, (int) (byte) 0);
        int[] intArray24 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray13, 100, 0);
        int[] intArray27 = org.apache.commons.lang3.Conversion.longToIntArray((long) (-1), (int) (byte) 10, intArray24, 2, (int) (byte) -16);
        int[] intArray30 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 100, 13, intArray27, (int) '5', (int) (short) 0);
        java.lang.Class<?> wildcardClass31 = intArray27.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test10064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10064");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray7, 10, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) '2', booleanArray14, (int) '5', 0);
        byte byte24 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray19, (int) (byte) 1, (byte) -16, (-1), 0);
        // The following exception was thrown during execution in test generation
        try {
            char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray19, 52);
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
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'b' + "'", char15 == 'b');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'd' + "'", char16 == 'd');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + byte24 + "' != '" + (byte) -16 + "'", byte24 == (byte) -16);
    }

    @Test
    public void test10065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10065");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5, 2);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.longToBinary((long) 'c', (int) '1', booleanArray5, 3, (-1));
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        // The following exception was thrown during execution in test generation
        try {
            int int21 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray5, 11, (int) (short) 0, (int) (short) -16, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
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
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '2' + "'", char16 == '2');
    }

    @Test
    public void test10066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10066");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray17, 0, (int) (short) 0);
        long long25 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray20, 0, (long) 10487362, 99, (int) '#');
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) -1 + "'", short9 == (short) -1);
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 0 + "'", short14 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertTrue("'" + long25 + "' != '" + 10487362L + "'", long25 == 10487362L);
    }

    @Test
    public void test10067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10067");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h0000000000", (int) (short) -16, (long) 53, (int) (short) 23, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -16 out of bounds for length 11");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10068");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 257 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
    }

    @Test
    public void test10069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10069");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14, 5);
        long long26 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray14, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray14, 98, (int) (byte) 0);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 0, 52, booleanArray29, (int) ' ', (int) (short) 0);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray33);
        boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 23, 8, booleanArray33, 12, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 12, booleanArray33, (int) '1', (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '0' + "'", char21 == '0');
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 100L + "'", long26 == 100L);
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '2' + "'", char30 == '2');
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '2' + "'", char34 == '2');
        org.junit.Assert.assertNotNull(booleanArray37);
        assertBooleanArrayEquals(booleanArray37, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10070");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 97, (int) ' ', "8c004100000", 97, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10071");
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
        byte byte44 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, (-1), (byte) 10, (int) ' ', (int) (byte) 0);
        char char46 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, 0);
        char char48 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray51 = org.apache.commons.lang3.Conversion.longToBinary((long) 52, (int) (byte) 22, booleanArray12, 3, (int) 'd');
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
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '2' + "'", char28 == '2');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '4' + "'", char30 == '4');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '2' + "'", char31 == '2');
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 100 + "'", int36 == 100);
        org.junit.Assert.assertNotNull(booleanArray39);
        assertBooleanArrayEquals(booleanArray39, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte44 + "' != '" + (byte) 10 + "'", byte44 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char46 + "' != '" + '0' + "'", char46 == '0');
        org.junit.Assert.assertTrue("'" + char48 + "' != '" + '2' + "'", char48 == '2');
    }

    @Test
    public void test10072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10072");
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
            long long40 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray35, 53, 257L, (-16), 56);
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
    public void test10073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10073");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("3", 99, 12, (-16), (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10074");
        short[] shortArray12 = new short[] {};
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray12, (int) (short) 1, (int) (byte) 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray20, (int) (short) 100, 0);
        int int28 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray23, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray23, 1, (int) (byte) 0);
        short[] shortArray34 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray31, (int) '0', (int) (short) -1);
        long long39 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray31, (int) '0', 53L, 48, (int) (byte) -1);
        short[] shortArray42 = org.apache.commons.lang3.Conversion.intToShortArray(5, (int) (short) 100, shortArray31, (int) '1', (int) (short) 0);
        short[] shortArray45 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, (-1), shortArray42, (int) (short) 0, (int) (byte) -1);
        java.lang.Class<?> wildcardClass46 = shortArray45.getClass();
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
        org.junit.Assert.assertTrue("'" + long39 + "' != '" + 53L + "'", long39 == 53L);
        org.junit.Assert.assertNotNull(shortArray42);
        org.junit.Assert.assertArrayEquals(shortArray42, new short[] {});
        org.junit.Assert.assertNotNull(shortArray45);
        org.junit.Assert.assertArrayEquals(shortArray45, new short[] {});
        org.junit.Assert.assertNotNull(wildcardClass46);
    }

    @Test
    public void test10075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10075");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray7, 0, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.longToBinary(54307L, (int) '4', booleanArray11, 8, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 22, 2, booleanArray14, (int) 'c', (int) (short) 257);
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
    public void test10076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10076");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray7, (-1), (int) (byte) 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 0, 0L, 8, 50);
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, 54, 10487362, 97, (int) (short) 10);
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
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 0L + "'", long15 == 0L);
    }

    @Test
    public void test10077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10077");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("230000000000", 5, (short) (byte) 22, (int) '1', (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10078");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        short short32 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray10, (int) '0', (short) (byte) -1, 35, 0);
        boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.intToBinary(48, 0, booleanArray10, 100, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            int int40 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray35, 2, (int) 'a', (int) '2', 35);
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
        org.junit.Assert.assertTrue("'" + short32 + "' != '" + (short) -1 + "'", short32 == (short) -1);
        org.junit.Assert.assertNotNull(booleanArray35);
        assertBooleanArrayEquals(booleanArray35, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10079");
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
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) '1', (long) 97, (int) (short) 0, 10487362);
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
        org.junit.Assert.assertTrue("'" + byte35 + "' != '" + (byte) 0 + "'", byte35 == (byte) 0);
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
    }

    @Test
    public void test10080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10080");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("", 3, (short) (byte) -1, 1, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 3 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10081");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 1, 32, shortArray17, 13, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray(0L, 0, shortArray17, 1, 0);
        short[] shortArray26 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 0, (int) (byte) 100, shortArray23, 5, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int31 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray23, 51, (int) (short) 23, 51, 4);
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
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray26);
        org.junit.Assert.assertArrayEquals(shortArray26, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10082");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14, (int) (byte) 1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', (int) '8', booleanArray14, (int) 'b', (int) (short) 0);
        byte byte39 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, (int) 'd', (byte) 0, (int) (short) 10, (int) (byte) 0);
        boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 1, (int) (byte) -1, booleanArray14, 50, 0);
        boolean[] booleanArray45 = org.apache.commons.lang3.Conversion.intToBinary((int) ' ', 5, booleanArray42, 52, (int) (byte) 0);
        long long50 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray45, 1, 17L, (-1), (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            char char52 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray45, (int) (short) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -13 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + byte39 + "' != '" + (byte) 0 + "'", byte39 == (byte) 0);
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray45);
        assertBooleanArrayEquals(booleanArray45, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + long50 + "' != '" + 17L + "'", long50 == 17L);
    }

    @Test
    public void test10083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10083");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray17, (int) '1', (int) (byte) -1);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray20, (int) (short) 1, (-1));
        long long33 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray20, 54, 2251799813685296L, (int) '0', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.intToShortArray(23, (int) (short) 1, shortArray20, 54, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 54 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + long33 + "' != '" + 2251799813685296L + "'", long33 == 2251799813685296L);
    }

    @Test
    public void test10084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10084");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 0, (int) 'b', 4, 2);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray(48, 53, shortArray12, (int) '4', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.longToShortArray(5L, (int) (short) 100, shortArray23, 0, (int) 'd');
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
    public void test10085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10085");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        int int34 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray26, 0, (int) ' ', 97, 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray26, 97, (-1));
        int int42 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray26, 97, (int) (byte) 100, 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long47 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray26, (int) '6', 1L, 56, (int) (short) 100);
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
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 32 + "'", int34 == 32);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 100 + "'", int42 == 100);
    }

    @Test
    public void test10086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10086");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("300001", (int) (byte) -16, (long) ' ', (int) '0', 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10087");
        int[] intArray15 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray15, 11, (int) (byte) 0);
        int[] intArray26 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, (int) '2', intArray15, (int) (byte) -1, (int) (byte) -1);
        long long31 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray26, (int) '4', (long) (short) -1, 11, (int) (short) 0);
        int[] intArray34 = org.apache.commons.lang3.Conversion.longToIntArray(54304L, 12, intArray26, 13, (-1));
        int[] intArray37 = org.apache.commons.lang3.Conversion.longToIntArray((long) 50, (int) '1', intArray26, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray40 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10487362, 51, intArray26, (int) '1', (int) 'a');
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
        org.junit.Assert.assertTrue("'" + long31 + "' != '" + (-1L) + "'", long31 == (-1L));
        org.junit.Assert.assertNotNull(intArray34);
        org.junit.Assert.assertArrayEquals(intArray34, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray37);
        org.junit.Assert.assertArrayEquals(intArray37, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test10088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10088");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray9, 11, (byte) 10, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.shortToBinary((short) 100, (int) (byte) 1, booleanArray9, (int) '#', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray9, (int) (short) 10, (long) (short) 23, (int) '3', (int) (byte) 22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test10089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10089");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        long long36 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray31, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        byte[] byteArray39 = org.apache.commons.lang3.Conversion.longToByteArray(32L, 0, byteArray31, 11, 0);
        byte[] byteArray42 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray39, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray45 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray42, (int) (byte) 10, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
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
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10090");
        short[] shortArray8 = new short[] {};
        int int13 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray8, (int) (short) 1, (int) (byte) 0);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray16, (int) (short) 100, 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray19, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray30 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) -16, 54, shortArray27, (int) '6', 35);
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
    public void test10091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10091");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('4');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 98 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, true, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '2' + "'", char2 == '2');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '2' + "'", char3 == '2');
    }

    @Test
    public void test10092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10092");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, 0, (short) (byte) 10, 11, (int) (short) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10093");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h2300000000000", (-16), 0L, 0, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10094");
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
        char char39 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        boolean[] booleanArray42 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 1, (int) (short) -1, booleanArray32, (int) '4', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short47 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray32, (int) (short) 257, (short) 1, 12, (int) (short) 257);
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '8' + "'", char29 == '8');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + byte38 + "' != '" + (byte) 0 + "'", byte38 == (byte) 0);
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '0' + "'", char39 == '0');
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10095");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray19, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray((long) 53, 49, byteArray22, 32, (int) (byte) 0);
        short short30 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray25, 0, (short) 1, (int) (byte) 1, (int) (byte) -16);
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
        org.junit.Assert.assertTrue("'" + short30 + "' != '" + (short) 1 + "'", short30 == (short) 1);
    }

    @Test
    public void test10096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10096");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        long long14 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) (byte) -1, 0L, (int) 'd', (int) (byte) 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.intToBinary(0, 13, booleanArray3, 2, 51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 0L + "'", long14 == 0L);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'd' + "'", char15 == 'd');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'd' + "'", char16 == 'd');
    }

    @Test
    public void test10097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10097");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 8, byteArray4, 50, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, 98, (long) 1, 0, (int) (short) 257);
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
    }

    @Test
    public void test10098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10098");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) '2', 6, "", 8, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test10099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10099");
        byte[] byteArray0 = new byte[] {};
        short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (byte) 1, (short) 0, 0, 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 0, (long) '#', (int) '0', (int) '4');
        short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) 'a', (short) (byte) -16, (int) (byte) -16, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID22 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray0, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) 0 + "'", short10 == (short) 0);
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 35L + "'", long15 == 35L);
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) -16 + "'", short20 == (short) -16);
    }

    @Test
    public void test10100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10100");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 1, 35, "0", 97, (-16));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "0" + "'", str5, "0");
    }

    @Test
    public void test10101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10101");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('4');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 1, (int) '0', booleanArray5, 5, (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(52, 35, booleanArray5, (int) (byte) 1, 436207616);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, false, true, false });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '2' + "'", char9 == '2');
    }

    @Test
    public void test10102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10102");
        byte[] byteArray16 = new byte[] { (byte) 10, (byte) 0 };
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray16, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray16, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray24, (int) '2', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray24, (int) 'a', (int) (byte) 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray30, 13, (int) (short) -1);
        byte[] byteArray36 = org.apache.commons.lang3.Conversion.longToByteArray(100L, 8, byteArray33, 10487362, (int) (short) 0);
        byte[] byteArray39 = org.apache.commons.lang3.Conversion.intToByteArray(436207616, 0, byteArray33, 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray42 = org.apache.commons.lang3.Conversion.longToByteArray((-16L), 2, byteArray39, 99, 97);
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
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10103");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, (int) (short) 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 0);
        char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) (short) -1, (long) (byte) 10, (int) (short) 23, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'a' + "'", char8 == 'a');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'a' + "'", char10 == 'a');
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + 'a' + "'", char11 == 'a');
    }

    @Test
    public void test10104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10104");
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
            long long41 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray33, 10487362, (long) (short) 0, (int) (short) 100, 100);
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
    public void test10105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10105");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray7, 0, (int) (short) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray7, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray18, (int) '5', (-16));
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
    public void test10106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10106");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (short) 10, (-1), "h500000000000", 8, (-1));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h500000000000" + "'", str5, "h500000000000");
    }

    @Test
    public void test10107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10107");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray7, 10, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) '2', booleanArray14, (int) '5', 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'b' + "'", char15 == 'b');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'd' + "'", char16 == 'd');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'b' + "'", char20 == 'b');
    }

    @Test
    public void test10108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10108");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("0", 13, 100, (int) 'd', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
    }

    @Test
    public void test10109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10109");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        long long21 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) '0', (long) 100, (int) '0', 0);
        long long26 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 52, 97L, (int) 'd', (-1));
        int[] intArray29 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, (int) 'b', intArray11, (int) (short) -1, (int) (short) -1);
        int[] intArray32 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 35, intArray29, 52, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', 2, intArray29, 436207616, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 436207616 out of bounds for length 5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test10110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10110");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 1, (int) '6', "300001", (int) '2', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10111");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(10L, 3, "00000000000000", 0, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10112");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) '1', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray9, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) '4', byteArray9, 35, 0);
        short short33 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) (short) 0, (short) 23, (int) (short) -1, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.intToByteArray((int) ' ', 0, byteArray9, 0, 257);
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
        org.junit.Assert.assertTrue("'" + short33 + "' != '" + (short) 23 + "'", short33 == (short) 23);
    }

    @Test
    public void test10113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10113");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(0L, 257, "3", 35, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "3" + "'", str5, "3");
    }

    @Test
    public void test10114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10114");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.longToShortArray(0L, 0, shortArray14, 10, (int) (short) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray17, (int) 'b', 0L, (int) '3', (int) (short) -1);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray(52L, (int) (short) 1, shortArray17, (int) (byte) 23, (int) (short) -1);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] {});
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] {});
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] {});
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 0L + "'", long22 == 0L);
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] {});
    }

    @Test
    public void test10115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10115");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) '4', (-1), booleanArray10, (int) (short) 1, 0);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 52 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '0' + "'", char26 == '0');
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '2' + "'", char30 == '2');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '2' + "'", char31 == '2');
    }

    @Test
    public void test10116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10116");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h2300000000000", (int) (short) 0, 0, 3, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10117");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '#', 0, "", (int) '1', (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10118");
        int[] intArray9 = new int[] { '5' };
        int[] intArray12 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray9, (-1), (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray9, (int) (short) 1, 0);
        int[] intArray18 = org.apache.commons.lang3.Conversion.longToIntArray((long) 6, 0, intArray15, (int) 'c', (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray(0L, 6, intArray15, 1, (int) (short) 257);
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
    public void test10119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10119");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        long long7 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, (int) 'd', 100L, 0, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'b' + "'", char2 == 'b');
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'b' + "'", char9 == 'b');
    }

    @Test
    public void test10120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10120");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 10 };
        long long9 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) '4', 0, shortArray4, 10487362, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long17 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) 'c', (long) 2, (int) (byte) 1, (int) '4');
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
    public void test10121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10121");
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
        char char43 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray40);
        char char45 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray40, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char47 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray40, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=3");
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
        org.junit.Assert.assertTrue("'" + char43 + "' != '" + '2' + "'", char43 == '2');
        org.junit.Assert.assertTrue("'" + char45 + "' != '" + '0' + "'", char45 == '0');
    }

    @Test
    public void test10122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10122");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h2300000000000", 99, (byte) 1, 6, (int) (byte) 22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10123");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray10, 10, (int) (short) -1);
        byte byte30 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray25, (int) 'c', (byte) 100, (int) (short) -1, (int) (byte) -1);
        byte byte35 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray25, 1, (byte) 100, (int) '5', 0);
        boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.intToBinary((int) '4', 12, booleanArray25, (int) '#', (int) (byte) -16);
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '4' + "'", char22 == '4');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte30 + "' != '" + (byte) 100 + "'", byte30 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte35 + "' != '" + (byte) 100 + "'", byte35 == (byte) 100);
        org.junit.Assert.assertNotNull(booleanArray38);
        assertBooleanArrayEquals(booleanArray38, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10124");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray4, 0, (int) (short) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 10, 0L, 52, (int) (byte) -1);
        int int22 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, 11, 4, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID24 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray4, (int) 'c');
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
    }

    @Test
    public void test10125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10125");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray12, 10, (int) (short) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 13, booleanArray12, 8, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 0, booleanArray31, (int) '6', (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '4' + "'", char24 == '4');
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '2' + "'", char28 == '2');
        org.junit.Assert.assertNotNull(booleanArray31);
        assertBooleanArrayEquals(booleanArray31, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10126");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) '1', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray9, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 257, 97, byteArray25, (int) (short) 100, 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray((int) '3', (int) (short) 1, byteArray28, (int) '0', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID33 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray28, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10127");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", (int) '0', (short) (byte) 0, (int) 'd', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10128");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray12, 98, (long) '2', 0, (int) (short) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray12, 0, (int) (short) 0);
        short short25 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray20, (int) (short) 10, (short) (byte) 10, (int) (short) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray28 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray20, (int) '0', (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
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
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertTrue("'" + short25 + "' != '" + (short) 10 + "'", short25 == (short) 10);
    }

    @Test
    public void test10129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10129");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", 10, 1, 48, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10130");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 11, (byte) 10, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            byte byte21 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, (int) (byte) 22, (byte) 23, (int) (byte) -1, (int) '4');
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
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '2' + "'", char16 == '2');
    }

    @Test
    public void test10131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10131");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("000000ffffffffff", 100, 99, (int) (byte) 100, 436207616);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10132");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.longToBinary(10487362L, (-1), booleanArray29, 10487362, (-1));
        // The following exception was thrown during execution in test generation
        try {
            int int38 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray33, 32, 436207616, 10, 35);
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
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10133");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
        long long38 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray32, (int) (byte) 1, (long) '2', (int) (byte) -1, (int) (byte) 0);
        char char40 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            char char42 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32, 54);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=54");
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
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 50L + "'", long38 == 50L);
        org.junit.Assert.assertTrue("'" + char40 + "' != '" + '8' + "'", char40 == '8');
    }

    @Test
    public void test10134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10134");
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
        java.lang.Class<?> wildcardClass34 = booleanArray30.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test10135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10135");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        long long11 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray5, (int) 'd', 100L, 0, 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray5, 0, 0);
        short short20 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray15, 32, (short) (byte) 100, 10487362, (int) (byte) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray15);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray15);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray15);
        short short28 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray15, 51, (short) 0, (int) (byte) 10, (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) (byte) 22, booleanArray15, 0, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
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
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + 'b' + "'", char21 == 'b');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + 'b' + "'", char22 == 'b');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + 'b' + "'", char23 == 'b');
        org.junit.Assert.assertTrue("'" + short28 + "' != '" + (short) 0 + "'", short28 == (short) 0);
    }

    @Test
    public void test10136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10136");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        char char32 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.intToBinary((int) '5', (int) '4', booleanArray14, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, (int) (short) -16, booleanArray36, 3, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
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
        org.junit.Assert.assertNotNull(booleanArray36);
        assertBooleanArrayEquals(booleanArray36, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10137");
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray9, 97, 0);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray12, 10, (int) (short) -1);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray15);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.longToBinary((long) 35, (int) (short) -1, booleanArray15, (int) (short) 100, (-1));
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 3, booleanArray15, (int) '2', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 50 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'a' + "'", char16 == 'a');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { true, false, true, false });
    }

    @Test
    public void test10138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10138");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 10, (int) '6', "h2300000000000d0000000", (int) 'a', (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10139");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray13, (int) 'a', (byte) 10, (-1), 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray13);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray13);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.shortToBinary((short) 0, (int) (byte) 0, booleanArray13, (int) (byte) 0, 0);
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + byte18 + "' != '" + (byte) 10 + "'", byte18 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + 'b' + "'", char19 == 'b');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'd' + "'", char20 == 'd');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + 'b' + "'", char21 == 'b');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { true, false, true, true });
    }

    @Test
    public void test10140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10140");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray5, 52, (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 0, 35, byteArray5, 8, (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
    public void test10141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10141");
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
        byte byte42 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, (-1), (byte) 10, (int) ' ', (int) (byte) 0);
        char char44 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 0);
        char char46 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char48 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 52);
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
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '2' + "'", char29 == '2');
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 100 + "'", int34 == 100);
        org.junit.Assert.assertNotNull(booleanArray37);
        assertBooleanArrayEquals(booleanArray37, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte42 + "' != '" + (byte) 10 + "'", byte42 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char44 + "' != '" + '0' + "'", char44 == '0');
        org.junit.Assert.assertTrue("'" + char46 + "' != '" + '2' + "'", char46 == '2');
    }

    @Test
    public void test10142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10142");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        short short24 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, (int) '6', (short) 0, 0, (int) (byte) 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        int int30 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) (short) -1, (int) '1', 0, 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        long long36 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) '8', 13L, 48, 0);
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
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 13L + "'", long36 == 13L);
    }

    @Test
    public void test10143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10143");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("c", (int) 'a', (byte) 22, 97, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10144");
        java.util.UUID uUID2 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray7, 0, (int) (short) 0);
        long long20 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) (short) 10, 0L, 52, (int) (byte) -1);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray7, (int) '#', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 23, (int) 'b', byteArray7, 53, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 0L + "'", long20 == 0L);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10145");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray22, (int) 'b', 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray(1, 4, byteArray28, (int) (byte) 0, 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 1, (int) (short) 1, byteArray28, (int) '4', 0);
        long long39 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray28, (int) (short) 257, (long) 1, 52, 0);
        byte[] byteArray42 = org.apache.commons.lang3.Conversion.longToByteArray(48L, (int) (byte) 0, byteArray28, (int) '0', (int) (byte) 0);
        int int47 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray42, 10487362, 97, (int) (byte) 0, (int) (byte) 0);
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
        org.junit.Assert.assertTrue("'" + long39 + "' != '" + 1L + "'", long39 == 1L);
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 97 + "'", int47 == 97);
    }

    @Test
    public void test10146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10146");
        int[] intArray3 = new int[] { '5' };
        int[] intArray6 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray3, (-1), (-1));
        // The following exception was thrown during execution in test generation
        try {
            long long11 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray3, 0, 2L, 32, (int) '3');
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
    public void test10147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10147");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 48, booleanArray5, (int) (byte) 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long17 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, 48, (long) (-16), (-16), (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 48 out of bounds for length 4");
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
    }

    @Test
    public void test10148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10148");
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
        char char45 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34, 3);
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
        org.junit.Assert.assertTrue("'" + char45 + "' != '" + '0' + "'", char45 == '0');
    }

    @Test
    public void test10149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10149");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('8');
        // The following exception was thrown during execution in test generation
        try {
            char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, false, false });
    }

    @Test
    public void test10150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10150");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) '8', (short) 1, (int) '4', 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, (int) (byte) 1);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=100");
        } catch (java.lang.IllegalArgumentException e) {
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
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
    }

    @Test
    public void test10151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10151");
        java.util.UUID uUID8 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID8, byteArray11, (int) '1', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray11, (int) '2', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray11, 0, 2);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.intToByteArray((int) '4', (-1), byteArray11, (int) '1', (int) (byte) -1);
        int int38 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray33, (int) (byte) -1, (int) 'a', (int) '0', 0);
        int int43 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray33, 0, 53, (int) (short) 100, 0);
        short short48 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray33, 0, (short) 1, 32, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray51 = org.apache.commons.lang3.Conversion.intToByteArray(11, 97, byteArray33, 97, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 97 + "'", int38 == 97);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 53 + "'", int43 == 53);
        org.junit.Assert.assertTrue("'" + short48 + "' != '" + (short) 1 + "'", short48 == (short) 1);
    }

    @Test
    public void test10152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10152");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        short short20 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, (int) (short) 1, (short) 1, 8, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary((long) 50, 0, booleanArray8, (int) 'd', (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '0' + "'", char15 == '0');
        org.junit.Assert.assertTrue("'" + short20 + "' != '" + (short) 257 + "'", short20 == (short) 257);
    }

    @Test
    public void test10153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10153");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 4, booleanArray3, 10, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
    }

    @Test
    public void test10154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10154");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.intToBinary(100, 0, booleanArray2, 10, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot store to byte/boolean array because \"dst\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10155");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, 8, 5, 50, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10156");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray3, 97, 0);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        java.lang.Class<?> wildcardClass8 = booleanArray6.getClass();
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + '5' + "'", char7 == '5');
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test10157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10157");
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
        boolean[] booleanArray50 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, (int) (byte) 100, booleanArray47, (int) (short) 100, 0);
        byte byte55 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray50, 100, (byte) 0, (int) (short) -16, (int) (short) 0);
        char char56 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray50);
        char char57 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray50);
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
        org.junit.Assert.assertNotNull(booleanArray50);
        assertBooleanArrayEquals(booleanArray50, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte55 + "' != '" + (byte) 0 + "'", byte55 == (byte) 0);
        org.junit.Assert.assertTrue("'" + char56 + "' != '" + '2' + "'", char56 == '2');
        org.junit.Assert.assertTrue("'" + char57 + "' != '" + '2' + "'", char57 == '2');
    }

    @Test
    public void test10158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10158");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('1');
        long long8 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, 32, (long) 35, 32, (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.longToBinary((long) 53, 35, booleanArray3, 52, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, 51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=51");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, false, false });
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35L + "'", long8 == 35L);
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '8' + "'", char9 == '8');
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, false, false });
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '8' + "'", char13 == '8');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '1' + "'", char14 == '1');
    }

    @Test
    public void test10159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10159");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        char char7 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'a' + "'", char7 == 'a');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'a' + "'", char8 == 'a');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '5' + "'", char9 == '5');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '5' + "'", char10 == '5');
    }

    @Test
    public void test10160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10160");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000000000000", 99, (-16), 56, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10161");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.intToShortArray(32, (int) '2', shortArray14, (int) '0', 0);
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) '4', 53, shortArray28, (int) (byte) -1, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray28, (-1), (long) (byte) 22, (int) '5', (int) '5');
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
    public void test10162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10162");
        java.util.UUID uUID0 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray11, 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray19, (int) '2', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray19, (int) 'a', (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray25, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray28, 51, 48);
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
    public void test10163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10163");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("000000ffffffffff", (int) (short) 23, (byte) 0, 436207616, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10164");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray13, 52, (long) 10, (int) '4', 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 257, 5, shortArray13, 13, (int) (short) -1);
        long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray21, (int) '5', (long) 51, (int) (byte) -16, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            int int31 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray21, (int) '#', (int) 'c', 35, 436207616);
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
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 51L + "'", long26 == 51L);
    }

    @Test
    public void test10165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10165");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h2300000000000", (int) '#', (long) '4', 0, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 35 out of bounds for length 14");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10166");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray14, (int) (short) 100, 0);
        int int22 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray17, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray17, 1, (int) (byte) 0);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray17, 0, (int) (short) 100, (int) (byte) 0, (int) '4');
        java.lang.Class<?> wildcardClass31 = shortArray17.getClass();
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
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 100 + "'", int30 == 100);
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test10167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10167");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(10487362L, (int) (short) -16, "h5000000000", (int) (short) 0, 11);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "000024600a0" + "'", str5, "000024600a0");
    }

    @Test
    public void test10168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10168");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray5, (int) '2', 0);
        int int26 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray21, 2, 0, 97, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short31 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray21, (int) (short) 10, (short) (byte) 22, 8, (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
    }

    @Test
    public void test10169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10169");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 1, 8, "h0000000000", 257, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h0000000000" + "'", str5, "h0000000000");
    }

    @Test
    public void test10170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10170");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 23, 53, "", (int) (short) 100, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10171");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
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
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '0' + "'", char19 == '0');
    }

    @Test
    public void test10172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10172");
        byte[] byteArray12 = new byte[] {};
        short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray12, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray12, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray12, 52, (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray25, 0, (int) (short) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray(100, 50, byteArray28, (int) 'a', 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) -1, (int) (short) 10, byteArray31, (int) (byte) 0, (int) (byte) 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 0, (int) 'b', byteArray34, (int) 'a', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray40 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, (-16), byteArray34, 1, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertTrue("'" + short17 + "' != '" + (short) -1 + "'", short17 == (short) -1);
        org.junit.Assert.assertTrue("'" + short22 + "' != '" + (short) 0 + "'", short22 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
    }

    @Test
    public void test10173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10173");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("000000ffffffffff", 32, (byte) 0, 53, 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 0 + "'", byte5 == (byte) 0);
    }

    @Test
    public void test10174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10174");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray10, (int) '1', 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 32, 0, booleanArray10, 2, 2);
        long long37 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray32, (int) (short) 10, (long) 11, 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=35");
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
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 11L + "'", long37 == 11L);
    }

    @Test
    public void test10175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10175");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'b' + "'", char13 == 'b');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + 'b' + "'", char14 == 'b');
    }

    @Test
    public void test10176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10176");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray3, 0, 0);
        short short18 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray13, 32, (short) (byte) 100, 10487362, (int) (byte) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13, 0);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + short18 + "' != '" + (short) 100 + "'", short18 == (short) 100);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + 'b' + "'", char19 == 'b');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'b' + "'", char20 == 'b');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + 'b' + "'", char22 == 'b');
    }

    @Test
    public void test10177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10177");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray10 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray7, 97, 0);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray10, 10, (int) (short) -1);
        long long18 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, 12, (-1L), 2, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 10, 53, booleanArray10, 48, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + (-1L) + "'", long18 == (-1L));
    }

    @Test
    public void test10178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10178");
        java.util.UUID uUID4 = null;
        java.util.UUID uUID7 = null;
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, 0, 2, (int) ' ', 52);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID7, byteArray8, 4, 0);
        short short26 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 0, (short) 1, (int) 'a', (int) 'b');
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray(100, 48, byteArray8, (int) '2', (int) (short) 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray8, 0, 0);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.intToByteArray(0, (int) (short) 100, byteArray8, 100, 0);
        byte[] byteArray38 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) (short) 257, byteArray8, 100, 0);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) -1 + "'", short13 == (short) -1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 2 + "'", int18 == 2);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertTrue("'" + short26 + "' != '" + (short) 1 + "'", short26 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
    }

    @Test
    public void test10179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10179");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray10 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray7, 97, 0);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray10, 10, (int) (short) -1);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray13);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray13, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 0, (int) 'd', booleanArray13, (int) 'd', (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + 'a' + "'", char14 == 'a');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'a' + "'", char15 == 'a');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'a' + "'", char17 == 'a');
    }

    @Test
    public void test10180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10180");
        int[] intArray7 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray7, 11, (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) (short) 0, (long) 97, 4, 1);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 2, (long) (byte) 22, (int) '6', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 0L + "'", long12 == 0L);
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 1553L + "'", long20 == 1553L);
    }

    @Test
    public void test10181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10181");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        java.util.UUID uUID2 = null;
        byte[] byteArray7 = new byte[] {};
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray7, 52, (int) (byte) 0);
        short short25 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long30 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray7, 10, (int) (short) 0);
        byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray7, 0, 0);
        int int41 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, 0, (int) 'd', 35, 100);
        byte[] byteArray44 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray7, (int) '6', 0);
        byte[] byteArray47 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray44, 12, (int) (short) 0);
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
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 100 + "'", int41 == 100);
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] {});
    }

    @Test
    public void test10182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10182");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, 52, (long) 10, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int21 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray11, (int) 'b', 13, (-16), (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 10L + "'", long16 == 10L);
    }

    @Test
    public void test10183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10183");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 1, (int) (short) 0, "h2300000000000", 11, (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10184");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 23, (int) (short) 10, "h500000000000", (int) (short) -1, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h500000000000" + "'", str5, "h500000000000");
    }

    @Test
    public void test10185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10185");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray5, (-1), (int) (short) -1);
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray(11L, 52, intArray5, 97, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long26 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 48, (long) 10, (int) '0', 2);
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
    }

    @Test
    public void test10186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10186");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('2');
        byte byte6 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, 8, (byte) 10, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, 3);
        // The following exception was thrown during execution in test generation
        try {
            long long13 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, (int) '6', 32L, (int) (byte) 0, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 54 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, true, false });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 10 + "'", byte6 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '0' + "'", char8 == '0');
    }

    @Test
    public void test10187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10187");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray3, 0, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            long long14 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray7, 100, 54307L, (int) (short) -1, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '2' + "'", char9 == '2');
    }

    @Test
    public void test10188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10188");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("000000ffffffffff", 0, 50L, 0, 4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
    }

    @Test
    public void test10189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10189");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", 49, 99, (int) (byte) 1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10190");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray24);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray24, 4);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray24);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray24, 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray24);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, 98, booleanArray24, 257, 10487362);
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '1' + "'", char27 == '1');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
    }

    @Test
    public void test10191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10191");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.longToBinary(10487362L, (-1), booleanArray29, 10487362, (-1));
        char char34 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29);
        // The following exception was thrown during execution in test generation
        try {
            char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29, (int) (byte) -16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -13 out of bounds for length 6");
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
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
    }

    @Test
    public void test10192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10192");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.longToBinary(4L, 1, booleanArray8, 98, (int) (byte) -16);
        long long23 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, (int) '2', (long) 10, (int) (short) 100, 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=51");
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
        org.junit.Assert.assertTrue("'" + long23 + "' != '" + 10L + "'", long23 == 10L);
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + 'd' + "'", char24 == 'd');
    }

    @Test
    public void test10193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10193");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("3", 257, 13L, 97, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10194");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("000024600a0", (int) (byte) 100, (long) 23, 53, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10195");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) (short) 100, byteArray26, (int) (byte) 0, (int) (short) 0);
        java.lang.Class<?> wildcardClass33 = byteArray32.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass33);
    }

    @Test
    public void test10196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10196");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray17, (int) '1', (int) (byte) -1);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray20, (int) (short) 1, (-1));
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray20, (int) (byte) 1, (int) (short) -1);
        long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray31, 100, (long) 49, (int) ' ', 0);
        java.lang.Class<?> wildcardClass37 = shortArray31.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass37);
    }

    @Test
    public void test10197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10197");
        boolean[] booleanArray8 = new boolean[] { true, false, true, true };
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray8, 8, (int) (byte) 0);
        boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 100, booleanArray13, (int) (short) 1, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray16);
        // The following exception was thrown during execution in test generation
        try {
            int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray16, 53, (int) ' ', 12, 436207616);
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
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'd' + "'", char17 == 'd');
    }

    @Test
    public void test10198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10198");
        boolean[] booleanArray4 = new boolean[] { true, false, true, true };
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray4);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray4);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray4);
        // The following exception was thrown during execution in test generation
        try {
            int int12 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray4, 2, (int) (short) 0, (int) '4', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'd' + "'", char5 == 'd');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'd' + "'", char6 == 'd');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'b' + "'", char7 == 'b');
    }

    @Test
    public void test10199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10199");
        byte[] byteArray16 = new byte[] { (byte) 10, (byte) 0 };
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray16, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray16, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray24, (int) '2', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray24, (int) 'b', 0);
        byte[] byteArray33 = org.apache.commons.lang3.Conversion.intToByteArray(1, 4, byteArray30, (int) (byte) 0, 0);
        byte[] byteArray36 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 1, (int) (short) 1, byteArray30, (int) '4', 0);
        byte[] byteArray39 = org.apache.commons.lang3.Conversion.intToByteArray(2, (int) (short) 10, byteArray36, (int) (short) 257, (int) (byte) -16);
        byte[] byteArray42 = org.apache.commons.lang3.Conversion.longToByteArray(50L, (int) '5', byteArray39, (int) (short) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long47 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray42, 52, 32L, 52, 98);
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
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10200");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("", 4, (short) (byte) -1, (int) (short) 23, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10201");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray5, 1, (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        java.lang.Class<?> wildcardClass16 = booleanArray12.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test10202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10202");
        java.util.UUID uUID0 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray21, (int) 'a', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray27, (int) ' ', 0);
        long long35 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray27, 100, 49L, 53, (int) (byte) 0);
        byte[] byteArray38 = org.apache.commons.lang3.Conversion.intToByteArray(10487362, 10, byteArray27, 2, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray41 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray38, 2, 100);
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
        org.junit.Assert.assertTrue("'" + long35 + "' != '" + 49L + "'", long35 == 49L);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10203");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray11, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 22, (int) (byte) 1, intArray11, 35, (int) 'd');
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
    public void test10204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10204");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=35");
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
    public void test10205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10205");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray17, (int) '1', (int) (byte) -1);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray20, (int) (short) 1, (-1));
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray(50L, 10, shortArray28, 0, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray31, 56, 97L, 10487362, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
    }

    @Test
    public void test10206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10206");
        java.util.UUID uUID4 = null;
        java.util.UUID uUID7 = null;
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID7, byteArray10, (int) '1', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray10, (int) '2', 0);
        int int31 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) 'd', (int) (byte) -1, (int) (short) -1, (int) (short) 0);
        short short36 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray10, 0, (short) (byte) 1, 8, (int) (byte) 0);
        byte[] byteArray39 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray10, 23, 0);
        byte[] byteArray42 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 23, 0, byteArray10, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray45 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, (int) 'c', byteArray42, 8, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertTrue("'" + short36 + "' != '" + (short) 1 + "'", short36 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10207");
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
        // The following exception was thrown during execution in test generation
        try {
            char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray35, (int) (byte) 22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=22");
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
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '2' + "'", char32 == '2');
        org.junit.Assert.assertNotNull(booleanArray35);
        assertBooleanArrayEquals(booleanArray35, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10208");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, 5);
        long long24 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray12, 98, (int) (byte) 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27, 0);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, 3, booleanArray27, (int) (short) 0, (int) (byte) 1);
        short short37 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray27, 10487362, (short) 1, 4, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.intToBinary((int) '6', 52, booleanArray27, 10487362, (int) '#');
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
        org.junit.Assert.assertTrue("'" + short37 + "' != '" + (short) 1 + "'", short37 == (short) 1);
    }

    @Test
    public void test10209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10209");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) '2', 3, "23000000000", 0, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10210");
        short[] shortArray11 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray11, (int) 'd', (int) (short) 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) '5', (int) '0', 10487362, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, (int) (short) 1, shortArray19, (int) '6', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray(257L, 1, shortArray27, (int) (byte) 1, (int) '1');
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
        org.junit.Assert.assertNotNull(shortArray27);
        org.junit.Assert.assertArrayEquals(shortArray27, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
    }

    @Test
    public void test10211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10211");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -16, 5, "23000000000", 8, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10212");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("8c004100000", (int) (short) 10, (-16), 48, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10213");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29);
        int int35 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray29, (int) '4', 11, (int) (byte) 1, (int) (short) -1);
        byte byte40 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray29, (int) (byte) 0, (byte) 100, (int) (short) -1, (int) (byte) 0);
        short short45 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray29, (int) '8', (short) 1, 11, (int) (byte) 0);
        boolean[] booleanArray48 = org.apache.commons.lang3.Conversion.intToBinary(257, 49, booleanArray29, 99, 0);
        char char50 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray29, 2);
        char char52 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29, 0);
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
        org.junit.Assert.assertTrue("'" + short45 + "' != '" + (short) 1 + "'", short45 == (short) 1);
        org.junit.Assert.assertNotNull(booleanArray48);
        assertBooleanArrayEquals(booleanArray48, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char50 + "' != '" + '0' + "'", char50 == '0');
        org.junit.Assert.assertTrue("'" + char52 + "' != '" + '0' + "'", char52 == '0');
    }

    @Test
    public void test10214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10214");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        byte[] byteArray8 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray5, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray11 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray8, (-1), (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray11, 98, (long) '2', 0, (int) (short) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray11, 0, (int) (short) 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray19, (int) (short) 10, (short) (byte) 10, (int) (short) 10, 0);
        int int29 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray19, (int) 'b', 32, (int) '#', (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray19, (-16), (long) 51, 35, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 32 + "'", int29 == 32);
    }

    @Test
    public void test10215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10215");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 2, 49, "000024600a0", 5, (int) (short) 1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "000020600a0" + "'", str5, "000020600a0");
    }

    @Test
    public void test10216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10216");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("300001", 2, (short) 257, (-16), (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10217");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 8, byteArray6, 50, (int) (byte) -1);
        short short27 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, 97, (short) 1, (int) '3', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray((long) 11, 48, byteArray6, (int) 'd', (int) (short) -1);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) -1 + "'", short11 == (short) -1);
        org.junit.Assert.assertTrue("'" + short16 + "' != '" + (short) 0 + "'", short16 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertTrue("'" + short27 + "' != '" + (short) 1 + "'", short27 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
    }

    @Test
    public void test10218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10218");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("00000000000", 10, (byte) 100, (int) (short) 1, 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 100 + "'", byte5 == (byte) 100);
    }

    @Test
    public void test10219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10219");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        int int28 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (-1), (int) '4', 4, (int) (short) -1);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        java.lang.Class<?> wildcardClass30 = booleanArray8.getClass();
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 52 + "'", int28 == 52);
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertNotNull(wildcardClass30);
    }

    @Test
    public void test10220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10220");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 23, 10487362, "0", (int) (byte) -16, (int) (short) 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "0" + "'", str5, "0");
    }

    @Test
    public void test10221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10221");
        short[] shortArray7 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long12 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray7, (int) 'd', (int) (short) 0);
        int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) '5', (int) '0', 10487362, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) '4', 32, 10, 6);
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
    }

    @Test
    public void test10222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10222");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("8c004100000", 52, (byte) 10, 10, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10223");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        byte byte20 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) '5', 54, booleanArray8, 1, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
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
    public void test10224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10224");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray26, (int) ' ', 0);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray26, (int) (byte) 1, 56L, (int) (byte) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray37 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 23, 10487362, byteArray26, (int) (short) 23, 10487362);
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
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 56L + "'", long34 == 56L);
    }

    @Test
    public void test10225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10225");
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
            char char42 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 6");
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
    }

    @Test
    public void test10226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10226");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 23, (int) (short) 1, "00000000000", (int) (short) -1, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10227");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray16, (int) '2', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray16, (int) 'b', 0);
        long long27 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray22, (int) (byte) 0, (long) 1, (int) '2', (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray22, 2, (long) 11, (int) (short) 23, 32);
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
        org.junit.Assert.assertTrue("'" + long27 + "' != '" + 1L + "'", long27 == 1L);
    }

    @Test
    public void test10228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10228");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray21, 0, (int) (short) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray(100, 50, byteArray24, (int) 'a', 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray((long) 99, 49, byteArray24, (int) (byte) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID32 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray30, 98);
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
    }

    @Test
    public void test10229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10229");
        int[] intArray7 = new int[] { (short) 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 10, 11, intArray7, (int) (byte) 0, (int) (byte) -1);
        int[] intArray18 = org.apache.commons.lang3.Conversion.longToIntArray(0L, 0, intArray15, (int) '4', (int) (short) -1);
        int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, 52, intArray15, 5, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long26 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray21, (int) '5', 4503599627370507L, (int) (byte) 0, 48);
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
    public void test10230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10230");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray12, (int) (short) 100, 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray15, 0, (long) (short) 1, 0, 1);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, 0, 10487362, 12, 0);
        long long30 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray15, 0, 12L, 51, (int) (short) -16);
        int int35 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) 'c', (int) '4', 2, (int) (byte) -16);
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] {});
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 1L + "'", long20 == 1L);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 10487362 + "'", int25 == 10487362);
        org.junit.Assert.assertTrue("'" + long30 + "' != '" + 12L + "'", long30 == 12L);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 52 + "'", int35 == 52);
    }

    @Test
    public void test10231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10231");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, 11, booleanArray2, (int) 'd', (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10232");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 4);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + byte18 + "' != '" + (byte) 1 + "'", byte18 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '1' + "'", char20 == '1');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
    }

    @Test
    public void test10233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10233");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        int int17 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) (short) 100, (int) (short) 1, 4, (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            int int23 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 0, 0, 53, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test10234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10234");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray9, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) 'd', byteArray9, 0, 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(100L, 4, byteArray17, (int) '5', (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray17, 3, 50L, (int) (short) 10, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
    }

    @Test
    public void test10235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10235");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray0, 98, (short) 0, 8, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10236");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 99, booleanArray6, 0, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'd' + "'", char8 == 'd');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'b' + "'", char9 == 'b');
    }

    @Test
    public void test10237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10237");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("", 99, (short) 10, 53, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10238");
        java.util.UUID uUID0 = null;
        byte[] byteArray7 = new byte[] {};
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray7, 52, (int) (byte) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 8, byteArray7, 50, (int) (byte) -1);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray((long) 100, 10, byteArray7, 100, (int) (byte) 0);
        long long31 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray26, 4, 48L, 10487362, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray34 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray26, 8, (int) ' ');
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
        org.junit.Assert.assertTrue("'" + long31 + "' != '" + 48L + "'", long31 == 48L);
    }

    @Test
    public void test10239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10239");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.intToShortArray(1, (int) (short) 0, shortArray16, (int) (byte) 1, (int) (short) -1);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'd', 0, shortArray27, 48, 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray(56L, 0, shortArray30, (int) (byte) -16, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.intToShortArray((-16), 0, shortArray33, (int) (short) 23, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 1L + "'", long24 == 1L);
        org.junit.Assert.assertNotNull(shortArray27);
        org.junit.Assert.assertArrayEquals(shortArray27, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray30);
        org.junit.Assert.assertArrayEquals(shortArray30, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10240");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 49, 257L, (int) '4', 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10241");
        byte[] byteArray2 = new byte[] { (byte) 10, (byte) 0 };
        int int7 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray2, 13, 11L, (int) 'd', (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
    }

    @Test
    public void test10242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10242");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        long long21 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, (int) '5', (long) 98, (int) (short) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 51, (int) (byte) -16, (int) (short) 100, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 10L + "'", long16 == 10L);
        org.junit.Assert.assertTrue("'" + long21 + "' != '" + 98L + "'", long21 == 98L);
    }

    @Test
    public void test10243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10243");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29);
        int int35 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray29, (int) '4', 11, (int) (byte) 1, (int) (short) -1);
        byte byte40 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray29, (int) (byte) 0, (byte) 100, (int) (short) -1, (int) (byte) 0);
        char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29);
        boolean[] booleanArray44 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, 8, booleanArray29, (-1), 0);
        char char45 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray44);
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
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '2' + "'", char41 == '2');
        org.junit.Assert.assertNotNull(booleanArray44);
        assertBooleanArrayEquals(booleanArray44, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char45 + "' != '" + '0' + "'", char45 == '0');
    }

    @Test
    public void test10244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10244");
        byte[] byteArray8 = new byte[] {};
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short18 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray8, 52, (int) (byte) 0);
        short short26 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray8, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long31 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray8, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray8, 10, (int) (short) 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 5, byteArray34, (int) (short) 0, (int) (byte) 0);
        short short42 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray34, 100, (short) 1, 8, 0);
        int int47 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray34, 10487362, (int) '4', 50, 0);
        long long52 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray34, 5, 52L, 35, (-16));
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray55 = org.apache.commons.lang3.Conversion.intToByteArray(6, 0, byteArray34, (int) (short) 0, 32);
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
        org.junit.Assert.assertTrue("'" + short42 + "' != '" + (short) 1 + "'", short42 == (short) 1);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 52 + "'", int47 == 52);
        org.junit.Assert.assertTrue("'" + long52 + "' != '" + 52L + "'", long52 == 52L);
    }

    @Test
    public void test10245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10245");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        short short14 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray5, 1, (short) (byte) 100, (int) (byte) 10, (int) (short) -1);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5, (int) (short) 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) -16, 48, booleanArray5, 0, (int) (byte) 22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 100 + "'", short14 == (short) 100);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'b' + "'", char16 == 'b');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'b' + "'", char17 == 'b');
    }

    @Test
    public void test10246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10246");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, 99, "", 0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10247");
        int[] intArray15 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray15, 11, (int) (byte) 0);
        int[] intArray26 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray15, 100, 0);
        int[] intArray29 = org.apache.commons.lang3.Conversion.longToIntArray((long) (-1), (int) (byte) 10, intArray26, 2, (int) (byte) -16);
        int[] intArray32 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, 97, intArray26, (int) (short) 0, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray(51L, 51, intArray32, 13, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 13 out of bounds for length 5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test10248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10248");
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
        char char44 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray42, 0);
        char char45 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray42);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray48 = org.apache.commons.lang3.Conversion.longToBinary((long) 51, (int) (byte) 23, booleanArray42, 10, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + char44 + "' != '" + '0' + "'", char44 == '0');
        org.junit.Assert.assertTrue("'" + char45 + "' != '" + '2' + "'", char45 == '2');
    }

    @Test
    public void test10249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10249");
        java.util.UUID uUID4 = null;
        byte[] byteArray9 = new byte[] {};
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short19 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray9, 52, (int) (byte) 0);
        short short27 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray9, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray9, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray9, 10, (int) (short) 0);
        byte[] byteArray38 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray9, 0, 0);
        byte[] byteArray41 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -16, (int) (short) -1, byteArray9, 23, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray44 = org.apache.commons.lang3.Conversion.intToByteArray(436207616, 5, byteArray41, (int) (short) 23, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 23 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) -1 + "'", short14 == (short) -1);
        org.junit.Assert.assertTrue("'" + short19 + "' != '" + (short) 0 + "'", short19 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertTrue("'" + short27 + "' != '" + (short) 0 + "'", short27 == (short) 0);
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + (-1L) + "'", long32 == (-1L));
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
    }

    @Test
    public void test10250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10250");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray12, 0, (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.shortToBinary((short) 100, (int) (byte) -16, booleanArray12, 49, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 49 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '2' + "'", char34 == '2');
    }

    @Test
    public void test10251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10251");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('a');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            byte byte8 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, (int) ' ', (byte) 1, (int) 'c', 11);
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
    public void test10252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10252");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        java.lang.Class<?> wildcardClass10 = booleanArray6.getClass();
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'a' + "'", char8 == 'a');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'a' + "'", char9 == 'a');
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test10253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10253");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray12, 98, (long) '2', 0, (int) (short) -1);
        short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray12, 48, (short) (byte) 100, (int) 'd', (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, 98, byteArray12, 51, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID27 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray25, (int) (byte) 22);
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
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 50L + "'", long17 == 50L);
        org.junit.Assert.assertTrue("'" + short22 + "' != '" + (short) 100 + "'", short22 == (short) 100);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
    }

    @Test
    public void test10254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10254");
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
            boolean[] booleanArray36 = org.apache.commons.lang3.Conversion.intToBinary(436207616, (int) (short) 23, booleanArray32, 50, 13);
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '4' + "'", char33 == '4');
    }

    @Test
    public void test10255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10255");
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
            long long57 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray52, 35, 11L, 6, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
    public void test10256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10256");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 5);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray10, 98, (int) (byte) 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray25);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 0, 52, booleanArray25, (int) ' ', (int) (short) 0);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29);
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
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '2' + "'", char30 == '2');
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '2' + "'", char31 == '2');
    }

    @Test
    public void test10257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10257");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray29, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 0, 97, byteArray29, 97, 0);
        long long42 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray29, (int) (short) 10, 97L, 3, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID44 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray29, (int) (byte) 22);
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
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 100L + "'", long34 == 100L);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long42 + "' != '" + 97L + "'", long42 == 97L);
    }

    @Test
    public void test10258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10258");
        byte[] byteArray10 = new byte[] {};
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray10, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray10, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray10, 52, (int) (byte) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray23, 0, (int) (short) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray(100, 50, byteArray26, (int) 'a', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) -1, (int) (short) 10, byteArray29, (int) (byte) 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.intToByteArray(98, 0, byteArray29, (int) 'a', 54);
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
    public void test10259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10259");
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
            boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.longToBinary(436849163854938369L, 0, booleanArray10, (int) 'c', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 99 out of bounds for length 6");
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
    }

    @Test
    public void test10260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10260");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (byte) 1, booleanArray3, 5, (-1));
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
    }

    @Test
    public void test10261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10261");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.longToBinary(100L, 35, booleanArray8, 52, 0);
        byte byte29 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) (short) 100, (byte) 100, 54, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 23 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + byte29 + "' != '" + (byte) 100 + "'", byte29 == (byte) 100);
    }

    @Test
    public void test10262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10262");
        java.util.UUID uUID2 = null;
        java.util.UUID uUID3 = null;
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray28, 13, (int) (short) -1);
        long long36 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray31, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        int int41 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray31, 13, 10487362, 32, (int) (byte) 0);
        short short46 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray31, (-1), (short) 1, 52, 0);
        byte[] byteArray49 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID3, byteArray31, (int) '8', 0);
        byte[] byteArray52 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray31, 0, (int) (byte) 0);
        byte[] byteArray55 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'c', 52, byteArray52, 0, (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            int int60 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray52, 98, (int) 'c', (int) (short) 257, (int) (short) -16);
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
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 100L + "'", long36 == 100L);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 10487362 + "'", int41 == 10487362);
        org.junit.Assert.assertTrue("'" + short46 + "' != '" + (short) 1 + "'", short46 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10263");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray12, 0, (int) (short) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 1, 4, booleanArray12, (int) (short) 0, (int) (short) 0);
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
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '2' + "'", char34 == '2');
        org.junit.Assert.assertNotNull(booleanArray37);
        assertBooleanArrayEquals(booleanArray37, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10264");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("230000000000", 98, (byte) 1, (int) (byte) 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 1 + "'", byte5 == (byte) 1);
    }

    @Test
    public void test10265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10265");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID1 = null;
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, 0, (short) 10, (int) '4', (int) ' ');
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID1, byteArray7, 4, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray15, (int) (byte) 23, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 10 + "'", short12 == (short) 10);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
    }

    @Test
    public void test10266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10266");
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = org.apache.commons.lang3.Conversion.longToByteArray(54L, 12, byteArray2, (int) (short) 1, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10267");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('2');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 10, 100, booleanArray3, 32, 0);
        long long11 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) (short) 0, (long) 49, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short16 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) (byte) 23, (short) (byte) 10, (int) (byte) -16, 51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, false, true, false });
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 49L + "'", long11 == 49L);
    }

    @Test
    public void test10268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10268");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(54304L, 10487362, "", (int) ' ', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10269");
        java.util.UUID uUID6 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID6, byteArray9, (int) '1', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 0, byteArray22, 13, (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.longToByteArray((long) '0', 0, byteArray25, (int) (short) 0, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) '3', byteArray25, 4, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 48, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 48, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 48, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 48, (byte) 0 });
    }

    @Test
    public void test10270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10270");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) '0', (long) 'a', (int) (byte) 100, (int) (byte) 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 49 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '4' + "'", char17 == '4');
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 97L + "'", long22 == 97L);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
    }

    @Test
    public void test10271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10271");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("h2300000000000", 52, (short) 1, (-1), (int) (byte) -16);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 1 + "'", short5 == (short) 1);
    }

    @Test
    public void test10272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10272");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '4', 2, "3", (int) '2', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10273");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray0, 0, 257L, (int) (byte) -16, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10274");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        long long7 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, (int) 'd', 100L, 0, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, (int) (short) 0, (byte) 23, (int) 'd', (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'b' + "'", char2 == 'b');
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
    }

    @Test
    public void test10275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10275");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '0' + "'", char23 == '0');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '1' + "'", char25 == '1');
    }

    @Test
    public void test10276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10276");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        byte byte16 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray11, (int) 'a', (byte) 10, (-1), 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray11, 0);
        short short25 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray11, (int) '4', (short) (byte) 100, 3, 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + byte16 + "' != '" + (byte) 10 + "'", byte16 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'b' + "'", char17 == 'b');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'b' + "'", char18 == 'b');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'd' + "'", char20 == 'd');
        org.junit.Assert.assertTrue("'" + short25 + "' != '" + (short) 100 + "'", short25 == (short) 100);
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + 'b' + "'", char26 == 'b');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + 'b' + "'", char28 == 'b');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + 'b' + "'", char29 == 'b');
    }

    @Test
    public void test10277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10277");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(53L, 0, "000020600a0", (int) '2', 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10278");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray19, (int) '1', (int) (byte) -1);
        int int27 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray22, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray22, (int) (short) 1, (-1));
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray(50L, 10, shortArray30, 0, (int) (short) -1);
        int int38 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray33, 99, 100, 99, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.longToShortArray(0L, 10, shortArray33, 436207616, 52);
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
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 100 + "'", int38 == 100);
    }

    @Test
    public void test10279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10279");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray17, (int) '1', (int) (byte) -1);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray(49, 99, shortArray17, (int) (short) 100, (int) (byte) 0);
        long long28 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray17, (int) 'd', 8L, 53, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'c', 11, shortArray17, 35, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 35 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 8L + "'", long28 == 8L);
    }

    @Test
    public void test10280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10280");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray10, 10, (int) (short) -1);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', (int) '3', booleanArray10, (int) (byte) 100, 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            short short38 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray10, 3, (short) 23, 4, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '2' + "'", char28 == '2');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '2' + "'", char29 == '2');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
    }

    @Test
    public void test10281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10281");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3, (int) (byte) 1);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray10 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -16, 0, booleanArray3, (int) '6', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 54 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'd' + "'", char4 == 'd');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '5' + "'", char6 == '5');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
    }

    @Test
    public void test10282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10282");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 10487362, 4, "00000000000000", 13, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10283");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("8c004100000", (int) 'a', (byte) 23, (int) (byte) 10, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10284");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) '5', booleanArray3, 0, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray13);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray13);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray13);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'b' + "'", char10 == 'b');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + 'b' + "'", char14 == 'b');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'b' + "'", char15 == 'b');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'b' + "'", char16 == 'b');
    }

    @Test
    public void test10285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10285");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray14, (int) 'b', (int) (byte) 0);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, (int) '6', booleanArray14, 0, (int) (byte) 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.intToBinary(1, (int) (short) -1, booleanArray14, 100, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, (int) 'c', booleanArray14, 50, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte19 + "' != '" + (byte) 1 + "'", byte19 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10286");
        short[] shortArray12 = new short[] {};
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray12, (int) (short) 1, (int) (byte) 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray20, (int) (short) 100, 0);
        int int28 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray23, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray23, 1, (int) (byte) 0);
        short[] shortArray34 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray31, (int) '0', (int) (short) -1);
        long long39 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray31, (int) '0', 53L, 48, (int) (byte) -1);
        short[] shortArray42 = org.apache.commons.lang3.Conversion.intToShortArray(5, (int) (short) 100, shortArray31, (int) '1', (int) (short) 0);
        short[] shortArray45 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 0, shortArray42, 10, 0);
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
        org.junit.Assert.assertTrue("'" + long39 + "' != '" + 53L + "'", long39 == 53L);
        org.junit.Assert.assertNotNull(shortArray42);
        org.junit.Assert.assertArrayEquals(shortArray42, new short[] {});
        org.junit.Assert.assertNotNull(shortArray45);
        org.junit.Assert.assertArrayEquals(shortArray45, new short[] {});
    }

    @Test
    public void test10287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10287");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID3 = null;
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID3, byteArray6, (int) '1', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray6, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray6, 0, 52);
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
    }

    @Test
    public void test10288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10288");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 8, byteArray4, 50, (int) (byte) -1);
        short short25 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, 97, (short) 1, (int) '3', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int30 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, 99, (int) ' ', 0, (int) (short) 257);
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
        org.junit.Assert.assertTrue("'" + short25 + "' != '" + (short) 1 + "'", short25 == (short) 1);
    }

    @Test
    public void test10289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10289");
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
            int[] intArray41 = org.apache.commons.lang3.Conversion.longToIntArray(436849163854938369L, (int) 'b', intArray38, 48, (int) '6');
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
    public void test10290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10290");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'b' + "'", char2 == 'b');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + 'b' + "'", char3 == 'b');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'd' + "'", char4 == 'd');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'b' + "'", char5 == 'b');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'd' + "'", char6 == 'd');
    }

    @Test
    public void test10291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10291");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.longToBinary((long) 5, (int) '6', booleanArray3, 0, (int) (short) 1);
        int int14 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, 53, (int) '1', (int) (short) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short19 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) '1', (short) 100, 6, 97);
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 49 + "'", int14 == 49);
    }

    @Test
    public void test10292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10292");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray7, 10, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) '2', booleanArray14, (int) '5', 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray19);
        java.lang.Class<?> wildcardClass21 = booleanArray19.getClass();
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'b' + "'", char15 == 'b');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'd' + "'", char16 == 'd');
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'd' + "'", char20 == 'd');
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test10293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10293");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, (int) ' ', booleanArray3, (int) '#', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=49");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
    }

    @Test
    public void test10294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10294");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
    }

    @Test
    public void test10295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10295");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7, 0);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '4' + "'", char9 == '4');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '4' + "'", char10 == '4');
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '4' + "'", char12 == '4');
    }

    @Test
    public void test10296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10296");
        java.util.UUID uUID4 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, 0, 2, (int) ' ', 52);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray5, 4, 0);
        short short23 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 0, (short) 1, (int) 'a', (int) 'b');
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray(100, 48, byteArray5, (int) '2', (int) (short) 0);
        long long31 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, 98, (long) 5, (int) (short) 100, 0);
        long long36 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, (int) (short) 0, (long) 8, 35, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray39 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 1, (int) '#', byteArray5, (int) '#', (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) -1 + "'", short10 == (short) -1);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 2 + "'", int15 == 2);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertTrue("'" + short23 + "' != '" + (short) 1 + "'", short23 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertTrue("'" + long31 + "' != '" + 5L + "'", long31 == 5L);
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 8L + "'", long36 == 8L);
    }

    @Test
    public void test10297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10297");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray5, 1, (int) (byte) 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5, (int) (byte) 1);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '1' + "'", char14 == '1');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
    }

    @Test
    public void test10298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10298");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(3, (int) '2', "00200000000", 4, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10299");
        int[] intArray15 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray15, 11, (int) (byte) 0);
        int[] intArray26 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray15, 100, 0);
        int[] intArray29 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, 50, intArray26, (int) (byte) -1, (int) (byte) -1);
        long long34 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray26, (int) (short) 0, 0L, (int) '0', (-1));
        int[] intArray37 = org.apache.commons.lang3.Conversion.longToIntArray(1L, 0, intArray26, (int) '5', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray40 = org.apache.commons.lang3.Conversion.longToIntArray((long) 56, 56, intArray26, (int) (short) 1, 3);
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
    public void test10300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10300");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) '5', (int) 'c', shortArray4, (int) '6', (int) (short) -16);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-16), (int) '1', shortArray4, (int) '8', 0);
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] {});
    }

    @Test
    public void test10301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10301");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('8');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.intToBinary(0, 54, booleanArray3, (int) 'b', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, false, false });
    }

    @Test
    public void test10302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10302");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        int int26 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 11, (int) 'a', (int) '0', (int) (byte) 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        java.lang.Class<?> wildcardClass28 = booleanArray6.getClass();
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '2' + "'", char21 == '2');
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 97 + "'", int26 == 97);
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test10303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10303");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray11, 100, 0);
        int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', 52, intArray11, 10487362, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long30 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray25, 0, (long) 98, 257, 13);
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
    public void test10304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10304");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray3, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray3, (int) '3', (byte) 10, 3, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 51 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test10305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10305");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("230000000000", (int) '4', (long) 'c', 4, 51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10306");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        long long25 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) '5', (long) 98, (int) (short) 10, 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.intToShortArray(257, (int) (byte) 100, shortArray12, (int) '5', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (short) 257, (int) 'd', shortArray28, 51, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 10L + "'", long20 == 10L);
        org.junit.Assert.assertTrue("'" + long25 + "' != '" + 98L + "'", long25 == 98L);
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10307");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("00200000000", 13, (short) 100, (int) 'b', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10308");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray10, (int) '1', 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -16, (int) (short) -16, booleanArray10, (int) ' ', (int) '4');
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
    }

    @Test
    public void test10309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10309");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 10 };
        long long9 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.longToShortArray(53L, (int) (byte) 10, shortArray4, 100, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long17 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'd', (long) '2', 50, (int) 'd');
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
    public void test10310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10310");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray18, (int) 'a', (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray24, 13, (int) (short) -1);
        long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray27, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int37 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray27, 1, (int) (short) 10, 23, 10);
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
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 100L + "'", long32 == 100L);
    }

    @Test
    public void test10311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10311");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 52 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
    }

    @Test
    public void test10312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10312");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('1');
        long long10 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray5, 32, (long) 35, 32, (int) (short) 0);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.longToBinary((long) 53, 35, booleanArray5, 52, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.longToBinary((long) 49, 50, booleanArray5, (int) (short) 10, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    }

    @Test
    public void test10313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10313");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('d');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (short) 10, booleanArray3, (int) (byte) -1, 0);
        int int11 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, (int) 'd', (int) '2', 100, (int) (short) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 1);
        // The following exception was thrown during execution in test generation
        try {
            char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 52 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
    public void test10314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10314");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray7, (-1), (int) (short) 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray7, 1, (int) (byte) 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.longToBinary(97L, 1, booleanArray14, (int) '1', (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 49 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
    }

    @Test
    public void test10315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10315");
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
        char char43 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray42);
        char char44 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray42);
        int int49 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray42, 5, (int) '2', (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray52 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, (int) (byte) 100, booleanArray42, 5, 49);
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
        org.junit.Assert.assertTrue("'" + char43 + "' != '" + '2' + "'", char43 == '2');
        org.junit.Assert.assertTrue("'" + char44 + "' != '" + '0' + "'", char44 == '0');
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 50 + "'", int49 == 50);
    }

    @Test
    public void test10316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10316");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 257, 0, "00000000000", 2, 6);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "00101000000" + "'", str5, "00101000000");
    }

    @Test
    public void test10317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10317");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 22, 100, booleanArray12, 6, 0);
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
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '4' + "'", char31 == '4');
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10318");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray12, (int) '6', (short) 100, 8, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray(23, 53, byteArray12, 48, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID22 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray12, 11);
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
    public void test10319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10319");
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
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, 23, (long) 54, (int) (short) 100, 56);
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
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
        org.junit.Assert.assertTrue("'" + byte35 + "' != '" + (byte) 100 + "'", byte35 == (byte) 100);
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
    }

    @Test
    public void test10320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10320");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 1, byteArray21, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -16, (int) (short) 257, byteArray24, 51, (int) (byte) 23);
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
    public void test10321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10321");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, 1);
        java.lang.Class<?> wildcardClass31 = booleanArray10.getClass();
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
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '8' + "'", char30 == '8');
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test10322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10322");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 22, (-16), booleanArray9, (int) (byte) 100, (-16));
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, true, true });
    }

    @Test
    public void test10323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10323");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        long long25 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, 1, (long) (byte) -16, 53, 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 0, 53, shortArray12, 32, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray(2L, (int) 'a', shortArray12, (int) (byte) 22, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 1L + "'", long20 == 1L);
        org.junit.Assert.assertTrue("'" + long25 + "' != '" + (-16L) + "'", long25 == (-16L));
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10324");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        long long17 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) (byte) 1, 54L, (-1), (int) (short) -1);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) 'b', 50L, 2, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12, 257);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 257 out of bounds for length 4");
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
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 54L + "'", long17 == 54L);
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 50L + "'", long22 == 50L);
    }

    @Test
    public void test10325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10325");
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
        // The following exception was thrown during execution in test generation
        try {
            long long43 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray30, 0, (-16L), (int) (short) -16, 97);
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
        org.junit.Assert.assertTrue("'" + byte36 + "' != '" + (byte) 0 + "'", byte36 == (byte) 0);
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '0' + "'", char37 == '0');
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '2' + "'", char38 == '2');
    }

    @Test
    public void test10326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10326");
        short[] shortArray8 = new short[] {};
        int int13 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray16 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray8, (int) (short) 1, (int) (byte) 0);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray16, (int) (short) 100, 0);
        int int24 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray19, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray19, 1, (int) (byte) 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray27, (int) '0', (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int35 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray30, 50, (int) 'd', (int) (byte) -1, 50);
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
    public void test10327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10327");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID7 = null;
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID7, byteArray10, (int) '1', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray10, (int) '2', 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) '4', byteArray10, 35, 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '2', byteArray10, (int) ' ', (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray32, 10, 4);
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
    public void test10328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10328");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 257, 8, "", 35, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10329");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID3 = null;
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID3, byteArray6, (int) '1', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(4L, (int) (byte) 0, byteArray6, 32, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray6, (int) '#', (int) (byte) 1);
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
    public void test10330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10330");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h0000000000", (int) (short) -1, (byte) -16, (int) (byte) 0, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10331");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID3 = null;
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID3, byteArray6, (int) '1', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray6, (int) '2', 0);
        short short27 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray22, (int) '8', (short) (byte) 1, (int) '5', (int) (byte) 0);
        long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray22, 4, (long) '#', (int) '1', 0);
        int int37 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray22, 10487362, 0, 4, (-1));
        long long42 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray22, (int) (byte) 10, (long) 48, 0, 0);
        byte[] byteArray45 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray22, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short50 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray45, 48, (short) 0, 0, (int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 35L + "'", long32 == 35L);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertTrue("'" + long42 + "' != '" + 48L + "'", long42 == 48L);
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10332");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 11, (byte) 10, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            short short21 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray7, 0, (short) 0, (int) (short) 100, (int) (byte) -1);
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
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '2' + "'", char16 == '2');
    }

    @Test
    public void test10333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10333");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char5 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, (int) (byte) 0);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'd' + "'", char2 == 'd');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + 'b' + "'", char3 == 'b');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'd' + "'", char5 == 'd');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'd' + "'", char6 == 'd');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'b' + "'", char7 == 'b');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
    }

    @Test
    public void test10334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10334");
        java.util.UUID uUID0 = null;
        byte[] byteArray15 = new byte[] { (byte) 10, (byte) 0 };
        int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray15, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray15, 0, (int) (short) 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray23, (int) '2', 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray23, (int) 'a', (int) (byte) 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray29, 13, (int) (short) -1);
        long long37 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray32, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        byte[] byteArray40 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 0, 97, byteArray32, 97, 0);
        byte[] byteArray43 = org.apache.commons.lang3.Conversion.longToByteArray((long) (short) -1, 50, byteArray40, (int) (byte) 0, 1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray46 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray43, (int) (short) 23, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 100L + "'", long37 == 100L);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) -1, (byte) 0 });
    }

    @Test
    public void test10335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10335");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('1');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        short short7 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, (int) (byte) 10, (short) 10, (int) (byte) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 23 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '1' + "'", char2 == '1');
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) 10 + "'", short7 == (short) 10);
    }

    @Test
    public void test10336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10336");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 100, 99, "ff", 56, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10337");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h2300000000000d0000000", 3, (long) 5, 257, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10338");
        byte[] byteArray2 = new byte[] {};
        byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray2, (int) (short) -1, (int) (byte) 0);
        long long10 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, 0, (long) (byte) 10, 11, (int) '2');
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, 0, (-1L), 35, 0);
        java.lang.Class<?> wildcardClass16 = byteArray5.getClass();
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + (-1L) + "'", long15 == (-1L));
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test10339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10339");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("8c004100000", 100, (int) (byte) 22, (int) 'd', 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10340");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long29 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray6, 10, (int) (short) 0);
        byte[] byteArray35 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 5, byteArray32, (int) (short) 0, (int) (byte) 0);
        short short40 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray32, 100, (short) 1, 8, 0);
        int int45 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray32, 10487362, (int) '4', 50, 0);
        long long50 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray32, 5, 52L, 35, (-16));
        // The following exception was thrown during execution in test generation
        try {
            long long55 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray32, (int) ' ', (long) (short) 10, 0, 436207616);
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
        org.junit.Assert.assertTrue("'" + short24 + "' != '" + (short) 0 + "'", short24 == (short) 0);
        org.junit.Assert.assertTrue("'" + long29 + "' != '" + (-1L) + "'", long29 == (-1L));
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertTrue("'" + short40 + "' != '" + (short) 1 + "'", short40 == (short) 1);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 52 + "'", int45 == 52);
        org.junit.Assert.assertTrue("'" + long50 + "' != '" + 52L + "'", long50 == 52L);
    }

    @Test
    public void test10341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10341");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        long long8 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, 52, (long) 10487362, (int) (short) -1, (int) (short) -1);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray3, 1, 0);
        java.lang.Class<?> wildcardClass14 = booleanArray3.getClass();
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10487362L + "'", long8 == 10487362L);
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'b' + "'", char9 == 'b');
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'd' + "'", char10 == 'd');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test10342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10342");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 10, 99, booleanArray2, (-1), (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10343");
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
        byte[] byteArray46 = org.apache.commons.lang3.Conversion.intToByteArray((int) ' ', (int) '8', byteArray43, (int) (short) -16, 0);
        int int51 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray46, 97, (int) (byte) 10, 98, (int) (short) 0);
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
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 10 + "'", int51 == 10);
    }

    @Test
    public void test10344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10344");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 1, 8, byteArray6, 50, (int) (byte) -1);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray((long) 100, 10, byteArray6, 100, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short30 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) '2', (short) (byte) 100, 98, (int) (short) 257);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test10345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10345");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("000000ffffffffff", 52, (long) (-1), 2, 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10346");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID9 = null;
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int22 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID9, byteArray12, (int) '1', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray12, (int) '2', 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) '4', byteArray12, 35, 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '2', byteArray12, (int) ' ', (int) (byte) -16);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.intToByteArray(8, (int) (byte) 0, byteArray12, (int) '1', (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray40 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray37, (-16), 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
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
    public void test10347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10347");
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
        char char37 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
        char char38 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        // The following exception was thrown during execution in test generation
        try {
            short short43 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray32, 257, (short) (byte) 10, (int) (byte) -1, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 257 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '2' + "'", char34 == '2');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '2' + "'", char37 == '2');
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '0' + "'", char38 == '0');
    }

    @Test
    public void test10348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10348");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('4');
        byte byte10 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray5, 10487362, (byte) -16, 8, (int) (byte) -1);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, 12, booleanArray5, 35, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, 56, booleanArray5, (int) '5', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, false, true, false });
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) -16 + "'", byte10 == (byte) -16);
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { false, false, true, false });
    }

    @Test
    public void test10349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10349");
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray9, (int) (byte) 100, 0);
        boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 48, booleanArray9, (int) (byte) 0, (int) (byte) 0);
        long long21 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray9, (int) 'd', 8L, 0, 0);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 257, 8, booleanArray9, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.shortToBinary((short) 257, 5, booleanArray24, (int) (byte) 1, (int) 'a');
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
    }

    @Test
    public void test10350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10350");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray0, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10351");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('6');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 10, (int) (byte) -16, booleanArray3, 10, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3, 54);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 54 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, true, false });
    }

    @Test
    public void test10352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10352");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(8, 54, "3", 51, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10353");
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
        char char45 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray48 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 1, 50, booleanArray14, 49, (int) '1');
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
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '0' + "'", char32 == '0');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
        org.junit.Assert.assertTrue("'" + byte41 + "' != '" + (byte) -16 + "'", byte41 == (byte) -16);
        org.junit.Assert.assertNotNull(booleanArray44);
        assertBooleanArrayEquals(booleanArray44, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char45 + "' != '" + '2' + "'", char45 == '2');
    }

    @Test
    public void test10354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10354");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray27);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray27);
        long long35 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray27, 5, (long) (byte) -16, 54, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int40 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray27, 49, (-1), 97, 52);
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
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '2' + "'", char28 == '2');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '2' + "'", char30 == '2');
        org.junit.Assert.assertTrue("'" + long35 + "' != '" + (-16L) + "'", long35 == (-16L));
    }

    @Test
    public void test10355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10355");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray19, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray(100, 50, byteArray22, (int) 'a', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short30 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray22, (int) (short) 100, (short) (byte) -1, 99, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test10356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10356");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray18 = org.apache.commons.lang3.Conversion.shortToBinary((short) -16, (int) (short) 257, booleanArray8, (int) '3', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '4' + "'", char15 == '4');
    }

    @Test
    public void test10357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10357");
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
        char char36 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray35);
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
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
    }

    @Test
    public void test10358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10358");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, (int) (short) 0);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12, 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray12, 5, (int) (short) 1);
        char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, (int) (byte) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, 0);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char35 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (byte) 0, booleanArray12, 49, (int) (byte) -1);
        char char40 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray43 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) ' ', booleanArray12, 51, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '2' + "'", char26 == '2');
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '1' + "'", char31 == '1');
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '4' + "'", char33 == '4');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '4' + "'", char34 == '4');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '1' + "'", char35 == '1');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '4' + "'", char36 == '4');
        org.junit.Assert.assertNotNull(booleanArray39);
        assertBooleanArrayEquals(booleanArray39, new boolean[] { false, true, false, false, false, true });
        org.junit.Assert.assertTrue("'" + char40 + "' != '" + '1' + "'", char40 == '1');
    }

    @Test
    public void test10359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10359");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.intToShortArray(1, (int) (short) 0, shortArray16, (int) (byte) 1, (int) (short) -1);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'd', 0, shortArray27, 48, 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray(56L, 0, shortArray30, (int) (byte) -16, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'c', 0, shortArray30, (int) 'a', (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 1L + "'", long24 == 1L);
        org.junit.Assert.assertNotNull(shortArray27);
        org.junit.Assert.assertArrayEquals(shortArray27, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray30);
        org.junit.Assert.assertArrayEquals(shortArray30, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10360");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray19, (int) '1', (int) (byte) -1);
        int int27 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray22, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray22, (int) (short) 1, (-1));
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray(50L, 10, shortArray30, 0, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray(1553L, (int) (byte) -16, shortArray30, (int) (short) 1, (int) (short) 23);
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
    public void test10361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10361");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("300001", (int) (byte) 10, 0L, 99, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10362");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        short short32 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, (int) (short) -1, (short) (byte) 23, 0, (int) (short) -16);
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
        org.junit.Assert.assertTrue("'" + short32 + "' != '" + (short) 23 + "'", short32 == (short) 23);
    }

    @Test
    public void test10363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10363");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        long long34 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray29, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        int int39 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray29, 13, 10487362, 32, (int) (byte) 0);
        short short44 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray29, (-1), (short) 1, 52, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray47 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 22, 0, byteArray29, (int) (byte) 22, (int) '6');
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
        org.junit.Assert.assertTrue("'" + long34 + "' != '" + 100L + "'", long34 == 100L);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 10487362 + "'", int39 == 10487362);
        org.junit.Assert.assertTrue("'" + short44 + "' != '" + (short) 1 + "'", short44 == (short) 1);
    }

    @Test
    public void test10364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10364");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("300001", (int) 'b', (long) (short) 257, 56, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10365");
        byte[] byteArray8 = new byte[] {};
        byte[] byteArray11 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray8, (int) (short) -1, (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray11, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray((int) '8', (int) (short) 100, byteArray11, (int) '1', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) 1, (int) '3', byteArray11, (int) 'c', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray(0L, 4, byteArray11, (int) (byte) 0, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 100L + "'", long16 == 100L);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
    }

    @Test
    public void test10366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10366");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(51L, 0, "ff", (int) (byte) -16, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10367");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, 99, (short) (byte) 22, 100, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10368");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(11, (int) '4', booleanArray5, 48, (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        short short19 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray5, (int) '#', (short) -16, 52, 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'd' + "'", char13 == 'd');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + 'b' + "'", char14 == 'b');
        org.junit.Assert.assertTrue("'" + short19 + "' != '" + (short) -16 + "'", short19 == (short) -16);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + 'b' + "'", char20 == 'b');
    }

    @Test
    public void test10369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10369");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        byte byte16 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray11, (int) 'a', (byte) 10, (-1), 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray11);
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + byte16 + "' != '" + (byte) 10 + "'", byte16 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'b' + "'", char17 == 'b');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'b' + "'", char18 == 'b');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + 'd' + "'", char19 == 'd');
    }

    @Test
    public void test10370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10370");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000000000000", 12, 5L, 56, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10371");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray14, 48, 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(98L, (int) (short) 0, shortArray25, 0, (int) (byte) 0);
        long long33 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray28, 99, (long) (byte) -1, (int) 'c', (int) (byte) 0);
        short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray((-1L), (int) 'a', shortArray28, (int) 'a', (int) (byte) -16);
        int int41 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray28, (int) '0', (-1), 51, (int) (byte) 0);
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
        org.junit.Assert.assertNotNull(shortArray36);
        org.junit.Assert.assertArrayEquals(shortArray36, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + (-1) + "'", int41 == (-1));
    }

    @Test
    public void test10372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10372");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("hi!", (int) (byte) -16, (short) -1, (int) '2', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10373");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('4');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + '4' + "'", char3 == '4');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '2' + "'", char5 == '2');
    }

    @Test
    public void test10374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10374");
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
        // The following exception was thrown during execution in test generation
        try {
            char char41 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 10 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '4' + "'", char34 == '4');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '2' + "'", char36 == '2');
        org.junit.Assert.assertTrue("'" + char38 + "' != '" + '0' + "'", char38 == '0');
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '0' + "'", char39 == '0');
    }

    @Test
    public void test10375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10375");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("h0000000000", 0, 0L, 50, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
    }

    @Test
    public void test10376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10376");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray22, (int) 'b', 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray(1, 4, byteArray28, (int) (byte) 0, 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 1, (int) (short) 1, byteArray28, (int) '4', 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.intToByteArray(2, (int) (short) 10, byteArray34, (int) (short) 257, (int) (byte) -16);
        int int42 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray34, 13, (int) (short) 257, 35, (int) (short) -1);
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
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 257 + "'", int42 == 257);
    }

    @Test
    public void test10377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10377");
        java.util.UUID uUID0 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray21, (int) 'a', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray27, 13, (int) (short) -1);
        long long35 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray30, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        byte[] byteArray38 = org.apache.commons.lang3.Conversion.longToByteArray(32L, 0, byteArray30, 11, 0);
        byte[] byteArray41 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray38, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID43 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray38, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
        org.junit.Assert.assertTrue("'" + long35 + "' != '" + 100L + "'", long35 == 100L);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10378");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) (byte) 10, booleanArray3, (int) 'b', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) (byte) 22, (short) 23, (int) (byte) 23, 11);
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
    public void test10379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10379");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (-16), (short) (byte) 22, 23, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10380");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((-16L), 98, "000000ffffffffff", (int) '#', (int) (byte) -16);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "000000ffffffffff" + "'", str5, "000000ffffffffff");
    }

    @Test
    public void test10381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10381");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray8, 10, (int) (short) -1);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11);
        // The following exception was thrown during execution in test generation
        try {
            char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=3");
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
    }

    @Test
    public void test10382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10382");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("000000ffffffffff", (int) '8', 0, 23, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10383");
        java.util.UUID uUID0 = null;
        java.util.UUID uUID3 = null;
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID3, byteArray6, (int) ' ', (int) (byte) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, 97, byteArray22, (int) '5', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray28 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray22, (int) (short) 100, (int) (byte) 22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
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
    public void test10384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10384");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray17, (int) '1', (int) (byte) -1);
        int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray20, (int) (short) 1, (-1));
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray20, (int) (byte) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long36 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray20, 12, (long) (short) 23, (int) '5', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 12 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    }

    @Test
    public void test10385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10385");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 'a', (int) (short) 10, "", 50, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 50 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10386");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.longToShortArray(0L, 0, shortArray14, 10, (int) (short) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, 0, (long) 100, 2, (int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray(23L, (int) 'a', shortArray14, 0, 51);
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
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 100L + "'", long22 == 100L);
    }

    @Test
    public void test10387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10387");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("ff", (int) '6', 0L, (int) (byte) 100, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10388");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0(51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 51");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10389");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        long long26 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, 52, 54307L, (int) '8', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            byte byte34 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) (short) -1, (byte) 0, (int) '2', (-1));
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
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '8' + "'", char29 == '8');
    }

    @Test
    public void test10390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10390");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray10, (int) 'b', (int) (byte) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        short short29 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray10, 35, (short) (byte) 10, (int) '#', (int) (short) 0);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 22, (int) 'c', booleanArray10, 53, (int) (byte) 22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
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
        org.junit.Assert.assertTrue("'" + short29 + "' != '" + (short) 10 + "'", short29 == (short) 10);
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '2' + "'", char30 == '2');
    }

    @Test
    public void test10391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10391");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 49, booleanArray5, (int) (byte) 1, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) 'b', booleanArray5, (int) (byte) 0, 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, true });
    }

    @Test
    public void test10392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10392");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray12, 98, (long) '2', 0, (int) (short) -1);
        short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray12, 48, (short) (byte) 100, (int) 'd', (int) (short) 0);
        int int27 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, 35, 4, (int) (short) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -16, 48, byteArray12, (int) (byte) 100, 52);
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
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 50L + "'", long17 == 50L);
        org.junit.Assert.assertTrue("'" + short22 + "' != '" + (short) 100 + "'", short22 == (short) 100);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 4 + "'", int27 == 4);
    }

    @Test
    public void test10393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10393");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("300001", 10487362, (short) -16, 6, 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10394");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h2300000000000", 51, (int) 'a', 12, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10395");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary(11, (int) '4', booleanArray7, 48, (int) (byte) 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 1, 10, booleanArray7, 12, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 12 out of bounds for length 4");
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
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'd' + "'", char15 == 'd');
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'b' + "'", char16 == 'b');
    }

    @Test
    public void test10396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10396");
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
            char char42 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray34, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=99");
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
    public void test10397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10397");
        short[] shortArray9 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long14 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray9, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray9, (int) 'd', (int) (short) 0);
        int int22 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray17, (int) '5', (int) '0', 10487362, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (short) 23, (int) (byte) -1, shortArray17, (int) '#', 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray9);
        org.junit.Assert.assertArrayEquals(shortArray9, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 1L + "'", long14 == 1L);
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 48 + "'", int22 == 48);
    }

    @Test
    public void test10398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10398");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('4');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, (int) (byte) 0);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + '2' + "'", char5 == '2');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '4' + "'", char6 == '4');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + '4' + "'", char7 == '4');
    }

    @Test
    public void test10399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10399");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, 53, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10400");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) 1, 32, shortArray17, 13, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray(0L, 0, shortArray17, 1, 0);
        long long28 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray23, 2, (long) '2', (int) (byte) 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) 1, 100, shortArray23, 1, (int) ' ');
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
    public void test10401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10401");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] { (byte) 10, (byte) 0 };
        int int8 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray3, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray3, 5, 10487362L, 97, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10402");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('0');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.intToBinary((-1), 4, booleanArray5, (int) '8', (int) (byte) -1);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 0, (int) ' ', booleanArray5, (int) (byte) 10, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5, (int) (byte) 22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=22");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false, false, false, false });
    }

    @Test
    public void test10403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10403");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray5, 0, 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, (int) '8', booleanArray8, 99, 12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + 'a' + "'", char10 == 'a');
    }

    @Test
    public void test10404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10404");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27);
        int int33 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray27, (int) '4', 11, (int) (byte) 1, (int) (short) -1);
        char char34 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27);
        // The following exception was thrown during execution in test generation
        try {
            char char36 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 8 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 11 + "'", int33 == 11);
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
    }

    @Test
    public void test10405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10405");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.longToShortArray(10487362L, (int) (short) 0, shortArray6, 13, 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray(6, 100, shortArray6, 13, 0);
        int int22 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, (int) 'd', 2, (int) '0', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray(0, (int) (byte) 100, shortArray6, (int) (short) 100, 23);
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 2 + "'", int22 == 2);
    }

    @Test
    public void test10406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10406");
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
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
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
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '2' + "'", char36 == '2');
    }

    @Test
    public void test10407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10407");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 0, 48, "", (int) (byte) 1, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10408");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
    }

    @Test
    public void test10409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10409");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(0, (int) (byte) 1, "000024600a0", (int) '2', 50);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10410");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) -16, (int) 'd', "h0000000000", 4, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10411");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("ff", (int) '1', (short) 0, (int) '5', 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10412");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('3');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.intToBinary(0, 5, booleanArray3, (int) (byte) -16, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short11 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, 12, (short) 0, (int) (short) 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 12 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, false, false });
    }

    @Test
    public void test10413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10413");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray33 = org.apache.commons.lang3.Conversion.intToShortArray(11, (int) (byte) 10, shortArray14, 1, (int) (byte) 0);
        short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray((long) 52, (int) (byte) -16, shortArray33, (int) (byte) 0, 3);
        // The following exception was thrown during execution in test generation
        try {
            int int41 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray33, 10, 50, (int) '0', (int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) 0, (short) 52, (short) 0, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) 0, (short) 52, (short) 0, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 10L + "'", long22 == 10L);
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] { (short) 0, (short) 52, (short) 0, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] { (short) 0, (short) 52, (short) 0, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray36);
        org.junit.Assert.assertArrayEquals(shortArray36, new short[] { (short) 0, (short) 52, (short) 0, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10414");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('0');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 6, booleanArray5, 100, (int) (short) 0);
        char char10 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 0);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.intToBinary(53, 6, booleanArray8, 32, (int) (short) 0);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, false, false, false });
        org.junit.Assert.assertTrue("'" + char10 + "' != '" + '0' + "'", char10 == '0');
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] { false, false, false, false });
    }

    @Test
    public void test10415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10415");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray5, 97, 0);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray8, 10, (int) (short) -1);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray11);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray11);
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray11, 8, (-1), (int) (byte) 23, (int) ' ');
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
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'a' + "'", char12 == 'a');
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'a' + "'", char13 == 'a');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + 'a' + "'", char14 == 'a');
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + 'a' + "'", char15 == 'a');
    }

    @Test
    public void test10416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10416");
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray9, (int) (byte) 100, 0);
        boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 48, booleanArray9, (int) (byte) 0, (int) (byte) 0);
        long long21 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray9, (int) 'd', 8L, 0, 0);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 257, 8, booleanArray9, 10, 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray9);
        char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 1, (int) (short) 0, booleanArray9, (int) (byte) 0, (int) (byte) -1);
        byte byte35 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray9, (int) '1', (byte) 100, (-16), (int) (short) -16);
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + 'b' + "'", char27 == 'b');
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + byte35 + "' != '" + (byte) 100 + "'", byte35 == (byte) 100);
    }

    @Test
    public void test10417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10417");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 0, 35, "000024600a0", (-16), 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10418");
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
            char char44 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray42, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=49");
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
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 100 + "'", int36 == 100);
        org.junit.Assert.assertNotNull(booleanArray39);
        assertBooleanArrayEquals(booleanArray39, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(booleanArray42);
        assertBooleanArrayEquals(booleanArray42, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10419");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray7, 10, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray14);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        char char19 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray14);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 52, booleanArray14, (int) '1', (int) 'b');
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
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'd' + "'", char16 == 'd');
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'd' + "'", char17 == 'd');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'b' + "'", char18 == 'b');
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + 'b' + "'", char19 == 'b');
    }

    @Test
    public void test10420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10420");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        short[] shortArray28 = org.apache.commons.lang3.Conversion.intToShortArray(32, (int) '2', shortArray14, (int) '0', 0);
        short[] shortArray31 = org.apache.commons.lang3.Conversion.longToShortArray((long) '4', 53, shortArray28, (int) (byte) -1, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int36 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray28, 0, 53, 3, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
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
    public void test10421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10421");
        int[] intArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray0, (int) '2', (long) 3, 5, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10422");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, 0, "0", 13, (-1));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "0" + "'", str5, "0");
    }

    @Test
    public void test10423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10423");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, (int) (short) 100, (long) '1', 10, 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) -16, byteArray6, (int) (short) 10, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 12, byteArray6, (int) (short) 23, (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) -1 + "'", short11 == (short) -1);
        org.junit.Assert.assertTrue("'" + short16 + "' != '" + (short) 0 + "'", short16 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 49L + "'", long24 == 49L);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
    }

    @Test
    public void test10424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10424");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray10 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray7, 97, 0);
        boolean[] booleanArray13 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) -1, booleanArray10, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray16 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) (short) 10, booleanArray13, (int) '1', 32);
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
    }

    @Test
    public void test10425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10425");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", (-1), 11, 4, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10426");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            short short7 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, (int) (byte) -16, (short) (byte) 23, 10487362, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '5' + "'", char2 == '5');
    }

    @Test
    public void test10427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10427");
        short[] shortArray11 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray11, (int) 'd', (int) (short) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -16, 0, shortArray11, (int) '6', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray(54L, (int) (short) 0, shortArray11, (int) '6', (int) (byte) 22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 1L + "'", long16 == 1L);
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray22);
        org.junit.Assert.assertArrayEquals(shortArray22, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
    }

    @Test
    public void test10428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10428");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray14, (int) (short) 100, 0);
        int int22 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray17, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray17, 1, (int) (byte) 0);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray17, 0, (int) (byte) -16, (-1), (int) (short) 100);
        // The following exception was thrown during execution in test generation
        try {
            long long35 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray17, 10487362, (long) (short) 100, (int) (short) 10, (int) (byte) 22);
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
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-16) + "'", int30 == (-16));
    }

    @Test
    public void test10429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10429");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray24);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) '#', (int) (short) -1, booleanArray24, 49, (int) (short) -16);
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) 1 + "'", byte15 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '4' + "'", char21 == '4');
        org.junit.Assert.assertNotNull(booleanArray24);
        assertBooleanArrayEquals(booleanArray24, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '0' + "'", char25 == '0');
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10430");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit((int) (byte) 22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 22");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10431");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray4, 0, (int) (short) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 10, 0L, 52, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long22 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, 0, (long) 54, (int) (byte) -16, 54);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 0L + "'", long17 == 0L);
    }

    @Test
    public void test10432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10432");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("00000000000", (int) '8', (byte) 22, 98, (int) (short) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10433");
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
        char char45 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray43, (int) (short) 0);
        char char46 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray43);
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
        org.junit.Assert.assertTrue("'" + char45 + "' != '" + '4' + "'", char45 == '4');
        org.junit.Assert.assertTrue("'" + char46 + "' != '" + '4' + "'", char46 == '4');
    }

    @Test
    public void test10434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10434");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h2300000000000d0000000", 49, 436849163854938369L, (int) 'd', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10435");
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
        char char39 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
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
        org.junit.Assert.assertTrue("'" + char39 + "' != '" + '1' + "'", char39 == '1');
    }

    @Test
    public void test10436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10436");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000000000000", (int) '4', (byte) 22, (int) (short) 1, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10437");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] {};
        byte[] byteArray6 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray3, (int) (short) -1, (int) (byte) 0);
        long long11 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, 0, (long) (byte) 10, 11, (int) '2');
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray6, 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short19 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) '#', (short) 257, (int) (byte) 1, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10L + "'", long11 == 10L);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
    }

    @Test
    public void test10438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10438");
        short[] shortArray2 = null;
        short[] shortArray5 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -16, 6, shortArray2, 8, (-16));
        org.junit.Assert.assertNull(shortArray5);
    }

    @Test
    public void test10439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10439");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray12, (int) 'b', (int) (byte) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.intToBinary(10, 10, booleanArray12, 0, (int) (short) -1);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray25);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, 12, booleanArray25, 2, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            char char31 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 35 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) 1 + "'", byte17 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
        org.junit.Assert.assertNotNull(booleanArray21);
        assertBooleanArrayEquals(booleanArray21, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '0' + "'", char22 == '0');
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '4' + "'", char26 == '4');
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test10440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10440");
        java.util.UUID uUID0 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray11, 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray19, (int) '2', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray19, (int) 'a', (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray25, 13, (int) (short) -1);
        long long33 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray28, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        int int38 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray28, 13, 10487362, 32, (int) (byte) 0);
        short short43 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray28, (-1), (short) 1, 52, 0);
        byte[] byteArray46 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray28, (int) '8', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short51 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray46, 50, (short) (byte) -16, 50, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 10487362 + "'", int38 == 10487362);
        org.junit.Assert.assertTrue("'" + short43 + "' != '" + (short) 1 + "'", short43 == (short) 1);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10441");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", (int) (short) 257, (byte) 1, (int) '#', 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10442");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, 35, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10443");
        java.util.UUID uUID2 = null;
        byte[] byteArray7 = new byte[] {};
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray7, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray10, (-1), (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray13, 98, (long) '2', 0, (int) (short) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray13, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'd', 8, byteArray21, 436207616, 5);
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
    public void test10444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10444");
        java.util.UUID uUID0 = null;
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) 0 };
        int int18 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray13, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray13, 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray21, (int) '2', 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray21, (int) 'a', (int) (byte) 0);
        byte[] byteArray30 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray27, 13, (int) (short) -1);
        long long35 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray30, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        byte[] byteArray38 = org.apache.commons.lang3.Conversion.longToByteArray(32L, 0, byteArray30, 11, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray41 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray30, (int) (short) -1, (int) 'a');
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
        org.junit.Assert.assertTrue("'" + long35 + "' != '" + 100L + "'", long35 == 100L);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10445");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (short) 0, (int) '6', "300001", (int) 'c', (int) (byte) 23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10446");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29);
        boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.longToBinary(10487362L, (-1), booleanArray29, 10487362, (-1));
        char char34 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29, 0);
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
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '2' + "'", char36 == '2');
    }

    @Test
    public void test10447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10447");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, (int) (byte) 1);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '8' + "'", char25 == '8');
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '2' + "'", char27 == '2');
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '4' + "'", char28 == '4');
    }

    @Test
    public void test10448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10448");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 11, (int) '1', "c", 436207616, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10449");
        int[] intArray15 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray15, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray15, 11, (int) (byte) 0);
        int[] intArray26 = org.apache.commons.lang3.Conversion.longToIntArray(49L, (int) 'a', intArray15, 0, 0);
        int[] intArray29 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 1, 10, intArray15, (int) '8', 0);
        int[] intArray32 = org.apache.commons.lang3.Conversion.longToIntArray((long) '0', (int) 'c', intArray15, 49, 0);
        int[] intArray35 = org.apache.commons.lang3.Conversion.longToIntArray(48L, (int) (byte) 1, intArray32, 97, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long40 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray32, 48, 100L, (int) '4', 13);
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
        org.junit.Assert.assertNotNull(intArray32);
        org.junit.Assert.assertArrayEquals(intArray32, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertNotNull(intArray35);
        org.junit.Assert.assertArrayEquals(intArray35, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test10450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10450");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + '5' + "'", char7 == '5');
    }

    @Test
    public void test10451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10451");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray29, 5);
        char char36 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29, 3);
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
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '2' + "'", char36 == '2');
    }

    @Test
    public void test10452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10452");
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
        byte[] byteArray46 = org.apache.commons.lang3.Conversion.intToByteArray((int) ' ', (int) '8', byteArray43, (int) (short) -16, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID48 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray43, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10453");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray22, (int) 'b', 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray(1, 4, byteArray28, (int) (byte) 0, 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 1, (int) (short) 1, byteArray28, (int) '4', 0);
        long long39 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray28, (int) (short) 257, (long) 1, 52, 0);
        byte[] byteArray42 = org.apache.commons.lang3.Conversion.longToByteArray(48L, (int) (byte) 0, byteArray28, (int) '0', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short47 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray28, (int) (short) 0, (short) (byte) 100, (int) (byte) 10, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + long39 + "' != '" + 1L + "'", long39 == 1L);
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10454");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 1, 32, "00000000000", (int) '0', (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10455");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, (int) (byte) 1, "ff", (int) (byte) -16, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10456");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('d');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (short) 10, booleanArray3, (int) (byte) -1, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, (int) (byte) 1);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            long long14 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, 257, (long) 52, 32, (int) 'c');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '6' + "'", char8 == '6');
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + 'd' + "'", char9 == 'd');
    }

    @Test
    public void test10457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10457");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray16, (int) (short) 1, (int) (short) -1);
        int int32 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray16, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        short[] shortArray35 = org.apache.commons.lang3.Conversion.intToShortArray(11, (int) (byte) 10, shortArray16, 1, (int) (byte) 0);
        long long40 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, 5, 54L, 35, 0);
        long long45 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, (int) '3', (long) (-1), (int) (short) -1, (int) (short) -16);
        short[] shortArray48 = org.apache.commons.lang3.Conversion.longToShortArray((long) 0, 53, shortArray16, 6, (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray51 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -16, 54, shortArray48, (int) '8', (int) (short) 100);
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
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long40 + "' != '" + 54L + "'", long40 == 54L);
        org.junit.Assert.assertTrue("'" + long45 + "' != '" + (-1L) + "'", long45 == (-1L));
        org.junit.Assert.assertNotNull(shortArray48);
        org.junit.Assert.assertArrayEquals(shortArray48, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10458");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 4, booleanArray3, 98, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            long long18 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) '0', 18014398509482035L, (int) (byte) 100, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'd' + "'", char13 == 'd');
    }

    @Test
    public void test10459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10459");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray8, (int) 'b', (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 0);
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '8' + "'", char22 == '8');
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '2' + "'", char23 == '2');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '4' + "'", char25 == '4');
    }

    @Test
    public void test10460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10460");
        boolean[] booleanArray10 = new boolean[] { true, false, true, true };
        char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray15 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray10, 8, (int) (byte) 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray15, 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray15);
        boolean[] booleanArray21 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -16, (int) 'd', booleanArray15, (int) (short) -1, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) 'c', 32, booleanArray15, (-1), 100);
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
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + 'd' + "'", char17 == 'd');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + 'b' + "'", char18 == 'b');
        org.junit.Assert.assertNotNull(booleanArray21);
        assertBooleanArrayEquals(booleanArray21, new boolean[] { true, false, true, true });
    }

    @Test
    public void test10461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10461");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h2300000000000d0000000", (int) '5', (short) 23, (int) '2', 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10462");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char5 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, (int) (byte) 0);
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, (int) (byte) 0);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'd' + "'", char2 == 'd');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + 'b' + "'", char3 == 'b');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'd' + "'", char5 == 'd');
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'b' + "'", char7 == 'b');
    }

    @Test
    public void test10463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10463");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray0, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10464");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) (short) 100, byteArray26, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short37 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray32, 97, (short) 100, 4, 97);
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
    public void test10465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10465");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("00101000000", (int) '2', (long) (short) -1, 50, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10466");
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
        boolean[] booleanArray45 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 53, booleanArray36, 0, (int) (byte) 0);
        char char46 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray45);
        char char48 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray45, 2);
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
        org.junit.Assert.assertNotNull(booleanArray45);
        assertBooleanArrayEquals(booleanArray45, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char46 + "' != '" + '2' + "'", char46 == '2');
        org.junit.Assert.assertTrue("'" + char48 + "' != '" + '0' + "'", char48 == '0');
    }

    @Test
    public void test10467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10467");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        int int28 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) 'd', (int) (byte) -1, (int) (short) -1, (int) (short) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray((int) '6', 98, byteArray7, 10, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID33 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray7, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10468");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("8c004100000", (int) '4', (-1L), 0, (int) (byte) 22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10469");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'a' + "'", char2 == 'a');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + 'a' + "'", char3 == 'a');
    }

    @Test
    public void test10470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10470");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, (int) (short) 1, "h2300000000000", 0, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10471");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) 'd', (short) 10, (int) 'd', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.longToByteArray((long) '5', (int) '6', byteArray4, 13, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long30 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (-16), (long) 35, 52, 12);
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
        org.junit.Assert.assertTrue("'" + short22 + "' != '" + (short) 10 + "'", short22 == (short) 10);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
    }

    @Test
    public void test10472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10472");
        byte[] byteArray14 = new byte[] { (byte) 10, (byte) 0 };
        int int19 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray14, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray14, 0, (int) (short) 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray22, (int) '2', 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray22, (int) 'a', (int) (byte) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray28, (int) ' ', 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 54, byteArray31, (int) (byte) -1, (int) (byte) 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 0, (int) '5', byteArray31, (-1), (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID39 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray31, 436207616);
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
    public void test10473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10473");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray32, 2);
        // The following exception was thrown during execution in test generation
        try {
            int int40 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray32, 257, (int) (byte) 0, 52, (int) (short) 257);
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '0' + "'", char35 == '0');
    }

    @Test
    public void test10474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10474");
        int[] intArray9 = new int[] { '5' };
        int[] intArray12 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray9, (-1), (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray9, (int) (short) 1, 0);
        int[] intArray18 = org.apache.commons.lang3.Conversion.longToIntArray((long) 6, 0, intArray15, (int) 'c', (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray(23L, 0, intArray18, 3, 4);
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
    public void test10475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10475");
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
        // The following exception was thrown during execution in test generation
        try {
            short short42 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray30, (int) '8', (short) 10, (int) (byte) 22, 49);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '0' + "'", char37 == '0');
    }

    @Test
    public void test10476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10476");
        byte[] byteArray20 = new byte[] { (byte) 10, (byte) 0 };
        int int25 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray20, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray20, 0, (int) (short) 0);
        byte[] byteArray31 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray28, (int) '2', 0);
        byte[] byteArray34 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray28, (int) 'a', (int) (byte) 0);
        byte[] byteArray37 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray34, 13, (int) (short) -1);
        int int42 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray34, 0, (int) ' ', 97, 0);
        byte[] byteArray45 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (-1), byteArray34, 97, (-1));
        byte[] byteArray48 = org.apache.commons.lang3.Conversion.longToByteArray(56L, (int) (short) 1, byteArray45, (int) (byte) -1, (int) (short) -1);
        byte[] byteArray51 = org.apache.commons.lang3.Conversion.longToByteArray((long) '6', 5, byteArray45, 2, 0);
        byte[] byteArray54 = org.apache.commons.lang3.Conversion.longToByteArray((long) 98, (int) ' ', byteArray51, 0, (-1));
        int int59 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray54, 100, 2, 11, (int) (short) 0);
        byte[] byteArray62 = org.apache.commons.lang3.Conversion.longToByteArray((long) (short) 100, 0, byteArray54, (int) (byte) 1, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID64 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray54, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 32 + "'", int42 == 32);
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 2 + "'", int59 == 2);
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 10, (byte) 0 });
    }

    @Test
    public void test10477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10477");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 257, (int) 'd', byteArray7, 0, 0);
        long long20 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray15, (int) (short) 0, (-536788991L), 99, (int) (byte) 23);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 100L + "'", long12 == 100L);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + (-536788991L) + "'", long20 == (-536788991L));
    }

    @Test
    public void test10478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10478");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray10, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 22, 12, booleanArray25, 35, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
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
    }

    @Test
    public void test10479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10479");
        java.util.UUID uUID4 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, 0, 2, (int) ' ', 52);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray5, 4, 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -16, 5, byteArray5, 0, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -16, 53, byteArray21, 0, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
    public void test10480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10480");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h2300000000000", 8, (byte) -1, (int) 'b', 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10481");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray19, (int) '1', (int) (byte) -1);
        int int27 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray22, (int) ' ', (int) '2', (int) '6', 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray(10L, (int) (short) 0, shortArray22, (int) (short) 1, (-1));
        short[] shortArray33 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 13, shortArray22, (int) (byte) 1, (int) (short) -1);
        short[] shortArray36 = org.apache.commons.lang3.Conversion.longToShortArray((long) 56, 51, shortArray33, 51, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int41 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray33, (int) '1', 10, (int) (short) -1, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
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
    public void test10482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10482");
        java.util.UUID uUID2 = null;
        byte[] byteArray3 = new byte[] {};
        short short8 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, 0, 2, (int) ' ', 52);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray3, 4, 0);
        int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray16, 0, 1, 13, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 1, 6, byteArray16, 257, 49);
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
    public void test10483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10483");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('2');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 10, 100, booleanArray3, 32, 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) (byte) 100, (byte) 1, (int) (short) -1, 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, false, true, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '2' + "'", char8 == '2');
    }

    @Test
    public void test10484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10484");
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
        boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.longToBinary(5L, (int) (short) 10, booleanArray12, (int) (byte) 1, (int) (short) -16);
        char char40 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray38, 0);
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
        org.junit.Assert.assertNotNull(booleanArray38);
        assertBooleanArrayEquals(booleanArray38, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char40 + "' != '" + '4' + "'", char40 == '4');
    }

    @Test
    public void test10485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10485");
        int[] intArray9 = new int[] { (short) 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray9, (-1), (int) (short) -1);
        long long22 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray9, (int) '8', 0);
        long long30 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) '8', (long) 50, 11, (int) (byte) -1);
        int[] intArray33 = org.apache.commons.lang3.Conversion.longToIntArray((long) 100, 0, intArray9, (int) '4', 0);
        int[] intArray36 = org.apache.commons.lang3.Conversion.longToIntArray(52L, 4, intArray9, 52, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray36, (int) (byte) 0, (-536788991L), 100, 10);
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
    public void test10486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10486");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 5);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray10, 98, (int) (byte) 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray25, 0);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, 3, booleanArray25, (int) (short) 0, (int) (byte) 1);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray25);
        short short36 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray25, 8, (short) 1, 257, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long41 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray25, (int) (short) 1, (long) 100, (int) (byte) 22, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertTrue("'" + short36 + "' != '" + (short) 1 + "'", short36 == (short) 1);
    }

    @Test
    public void test10487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10487");
        short[] shortArray14 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray14, (int) ' ', (int) (byte) 0);
        long long22 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray14, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray14, (int) (short) 1, (int) (short) -1);
        int int30 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        int int35 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, 50, (int) '#', 53, (int) (short) -1);
        short[] shortArray38 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, (int) '1', shortArray14, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.intToShortArray(56, (int) '3', shortArray14, 13, 2);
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
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 35 + "'", int35 == 35);
        org.junit.Assert.assertNotNull(shortArray38);
        org.junit.Assert.assertArrayEquals(shortArray38, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10488");
        short[] shortArray10 = new short[] {};
        int int15 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray10, (int) (short) 1, (int) (byte) 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray18, (int) (short) 100, 0);
        int int26 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray21, (int) (short) 0, (int) 'a', 35, (int) '8');
        short[] shortArray29 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) -1, 8, shortArray21, 1, (int) (byte) 0);
        short[] shortArray32 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', 32, shortArray29, (int) '0', (int) (short) -1);
        long long37 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray32, (int) 'a', 13L, 0, 0);
        short[] shortArray40 = org.apache.commons.lang3.Conversion.intToShortArray((int) '1', 11, shortArray32, 97, (-16));
        // The following exception was thrown during execution in test generation
        try {
            long long45 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray40, 56, 436207616L, (int) (byte) 22, (int) (byte) 10);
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
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 13L + "'", long37 == 13L);
        org.junit.Assert.assertNotNull(shortArray40);
        org.junit.Assert.assertArrayEquals(shortArray40, new short[] {});
    }

    @Test
    public void test10489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10489");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        short short28 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray23, (int) '8', (short) (byte) 1, (int) '5', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'c', (int) (byte) 23, byteArray23, (int) (short) 10, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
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
        org.junit.Assert.assertTrue("'" + short28 + "' != '" + (short) 1 + "'", short28 == (short) 1);
    }

    @Test
    public void test10490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10490");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
        char char34 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray32);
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
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
    }

    @Test
    public void test10491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10491");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (short) 100, (int) '8', "0", 51, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10492");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray9, 11, (byte) 10, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.shortToBinary((short) 100, (int) (byte) 1, booleanArray9, (int) '#', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray20, 53, (int) 'd', (int) 'c', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test10493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10493");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray11, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray11, 50, (int) (short) -1, (int) '6', (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'd' + "'", char7 == 'd');
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + 'b' + "'", char8 == 'b');
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + 'd' + "'", char13 == 'd');
    }

    @Test
    public void test10494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10494");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray15, (int) '1', (int) (byte) -1);
        int int23 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, 10487362, 52, (int) (short) -1, 0);
        short[] shortArray26 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) -1, (int) 'b', shortArray15, 2, (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            int int31 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray26, 257, (int) (byte) -16, (int) (short) 0, 100);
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
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 52 + "'", int23 == 52);
        org.junit.Assert.assertNotNull(shortArray26);
        org.junit.Assert.assertArrayEquals(shortArray26, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10495");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -1, (int) '3', "00000000000", (int) (short) 1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10496");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) '0', booleanArray5, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long17 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, 8, 0L, 5, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 8 out of bounds for length 4");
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
    }

    @Test
    public void test10497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10497");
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
        long long53 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray42, (int) (byte) 10, (long) 10487362, (int) '6', (int) (short) -16);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray56 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray42, (int) (byte) 0, (int) (short) 23);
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
        org.junit.Assert.assertTrue("'" + long53 + "' != '" + 10487362L + "'", long53 == 10487362L);
    }

    @Test
    public void test10498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10498");
        short[] shortArray16 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray19 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray16, (int) ' ', (int) (byte) 0);
        long long24 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray16, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray27 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'a', 100, shortArray16, 48, 0);
        short[] shortArray30 = org.apache.commons.lang3.Conversion.longToShortArray(98L, (int) (short) 0, shortArray27, 0, (int) (byte) 0);
        long long35 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray30, 99, (long) (byte) -1, (int) 'c', (int) (byte) 0);
        short[] shortArray38 = org.apache.commons.lang3.Conversion.longToShortArray((-1L), (int) 'a', shortArray30, (int) 'a', (int) (byte) -16);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.Conversion.longToShortArray((long) 32, 32, shortArray38, 35, 51);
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
        org.junit.Assert.assertTrue("'" + long35 + "' != '" + (-1L) + "'", long35 == (-1L));
        org.junit.Assert.assertNotNull(shortArray38);
        org.junit.Assert.assertArrayEquals(shortArray38, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
    }

    @Test
    public void test10499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10499");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            byte byte25 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 436207616, (byte) 0, (int) '6', 48);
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
    }

    @Test
    public void test10500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest20.test10500");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12, (int) (short) 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray12, (int) '1', 0);
        char char28 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        char char30 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, 0);
        char char31 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray12);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.longToBinary((long) 13, 4, booleanArray12, 0, (int) (byte) -1);
        char char36 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray34, 2);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray39 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray34, 12, 56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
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
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '0' + "'", char36 == '0');
    }
}

