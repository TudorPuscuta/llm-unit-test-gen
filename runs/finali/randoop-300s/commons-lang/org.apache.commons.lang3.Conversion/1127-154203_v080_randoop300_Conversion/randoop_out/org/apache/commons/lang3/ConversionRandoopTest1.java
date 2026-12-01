package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ConversionRandoopTest1 {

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
    public void test00501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00501");
        int[] intArray9 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray9, 11, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray20 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, (int) '5', intArray9, (int) (short) 100, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 0L + "'", long14 == 0L);
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test00502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00502");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, 35, 5, (int) (byte) 100, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00503");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, 11, "h5000000000", 0, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00504");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, 0, "h5000000000", (int) '4', (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00505");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (short) 100, 4, "", 52, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 52 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00506");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 1, 52, byteArray12, 100, (int) (short) -1);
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
    public void test00507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00507");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray7, (-1), (int) (short) 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray7, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.intToBinary((int) '0', 98, booleanArray14, 10, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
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
    }

    @Test
    public void test00508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00508");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray12, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) (short) 10, (-1), (int) (short) 10, (int) (byte) 10);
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
    public void test00509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00509");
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
            short short40 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray29, 0, (short) 0, 0, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
    }

    @Test
    public void test00510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00510");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) 0, 0, "", 97, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00511");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray16, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray22 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, 1, byteArray19, (int) (byte) -1, (int) '0');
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
    public void test00512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00512");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, (int) (short) 0, "", (int) '5', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00513");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray12);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray33 = org.apache.commons.lang3.Conversion.intToBinary((int) '#', (-1), booleanArray12, 13, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 13 out of bounds for length 6");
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
    }

    @Test
    public void test00514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00514");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", (int) (short) -1, (int) 'a', (int) 'd', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00515");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray4, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID14 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray12, 5);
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
    public void test00516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00516");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", (int) '0', 1L, 5, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 48 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00517");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("", 100, (short) (byte) -1, 2, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
    }

    @Test
    public void test00518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00518");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        long long37 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray29, (int) '5', (long) 5, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char39 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray29, (int) '#');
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
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 5L + "'", long37 == 5L);
    }

    @Test
    public void test00519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00519");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, (int) (short) 1, "hi!", (int) 'd', 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00520");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("hi!", (int) (byte) 1, 5, (int) (short) 100, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00521");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", (int) '8', (byte) 100, (int) '1', 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00522");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray7, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray10, 98, (short) 1, (int) (short) 0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test00523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00523");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, 0, "h5000000000", 0, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00524");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte27 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) (short) 1, (byte) 0, 97, (int) (byte) 100);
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
    }

    @Test
    public void test00525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00525");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray10, 5, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary((int) '1', 11, booleanArray10, (int) (short) 10, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 6");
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
    }

    @Test
    public void test00526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00526");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray5, 0, (int) (short) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, (int) (short) 10, 0L, 52, (int) (byte) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray5, (int) '#', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short26 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray21, (int) 'b', (short) -1, (int) '0', 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test00527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00527");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray26, 13, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 10, (int) 'a', byteArray29, (int) '2', 5);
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
    public void test00528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00528");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray9, 11, (byte) 10, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 2, booleanArray9, (int) (short) 10, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 4");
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
    }

    @Test
    public void test00529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00529");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", (int) (short) 10, 50L, (int) '0', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00530");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '0', 2, "h5000000000", (int) ' ', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00531");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 2, (int) (byte) 1, "hi!", 5, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00532");
        int[] intArray3 = new int[] { 10487362 };
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray6 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', 35, intArray3, 11, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new int[] { 10487362 });
    }

    @Test
    public void test00533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00533");
        int[] intArray11 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray19 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray11, 11, (int) (byte) 0);
        int[] intArray22 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray11, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray25 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 0, (int) (byte) 1, intArray22, (int) (byte) 0, 52);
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
    public void test00534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00534");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("hi!", (int) '2', (int) (byte) 1, (int) '#', 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
    }

    @Test
    public void test00535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00535");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit(35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00536");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray14, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((-1), 2, shortArray17, (int) 'b', (int) '5');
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
    public void test00537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00537");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        char char11 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, 98, booleanArray5, 8, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char11 + "' != '" + '4' + "'", char11 == '4');
    }

    @Test
    public void test00538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00538");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray8, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int28 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray23, (int) '1', 4, 4, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 49 out of bounds for length 6");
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
    }

    @Test
    public void test00539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00539");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit(98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 98");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00540");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray8, 10, (int) (short) -1);
        java.lang.Class<?> wildcardClass24 = booleanArray23.getClass();
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertNotNull(wildcardClass24);
    }

    @Test
    public void test00541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00541");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        int int18 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 0, (int) 'b', 4, 2);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray(17L, 5, shortArray10, 1, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10487362 + "'", int18 == 10487362);
    }

    @Test
    public void test00542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00542");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 0, (int) '2', "hi!", (int) ' ', 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00543");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray2, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, 10487362, (short) (byte) 0, 97, (int) '8');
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
    }

    @Test
    public void test00544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00544");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray2, 0, (long) '#', (int) '0', (int) '4');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 1, (int) (short) -1, byteArray2, (int) (short) 1, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 0 + "'", short12 == (short) 0);
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 35L + "'", long17 == 35L);
    }

    @Test
    public void test00545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00545");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(10, (int) (byte) 10, "", (int) '4', 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00546");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray10 = org.apache.commons.lang3.Conversion.intToByteArray((int) (short) 100, 98, byteArray2, (int) '5', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
    }

    @Test
    public void test00547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00547");
        byte[] byteArray2 = new byte[] { (byte) 10, (byte) 0 };
        int int7 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) '8', (short) 100, 98, 100);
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
    public void test00548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00548");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray10, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char32 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray30, 100);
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
    }

    @Test
    public void test00549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00549");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = new byte[] {};
        short short6 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray1, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray1, (int) (byte) 1, (short) 0, 0, 0);
        long long16 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray1, 0, (long) '#', (int) '0', (int) '4');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, (int) (short) -1, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) 0 + "'", short11 == (short) 0);
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 35L + "'", long16 == 35L);
    }

    @Test
    public void test00550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00550");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray8, (int) 'b', (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            short short23 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray8, (int) (short) 0, (short) 1, 52, (int) (byte) -1);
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
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
    }

    @Test
    public void test00551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00551");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) '4', 10, "hi!", (int) '2', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 50 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00552");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) ' ', 35, "hi!", (int) (byte) -1, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00553");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 10, (short) (byte) 0, (int) (byte) 1, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00554");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("", 32, (short) 10, 10487362, 0);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 10 + "'", short5 == (short) 10);
    }

    @Test
    public void test00555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00555");
        int int1 = org.apache.commons.lang3.Conversion.hexDigitToInt('5');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 5 + "'", int1 == 5);
    }

    @Test
    public void test00556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00556");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, (int) '1', "", (int) 'a', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00557");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", 2, (byte) 10, (int) '2', 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00558");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", 2, (short) (byte) 10, (int) '8', 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00559");
        byte[] byteArray0 = new byte[] {};
        short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (byte) 1, (short) 0, 0, 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 0, (long) '#', (int) '0', (int) '4');
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray0, (int) '#', 4, (int) 'a', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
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
    public void test00560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00560");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.longToBinary((-1L), (int) '#', booleanArray31, (int) '#', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 35 out of bounds for length 6");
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
    }

    @Test
    public void test00561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00561");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 1, (int) (short) -1, booleanArray34, 5, (int) 'a');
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
    }

    @Test
    public void test00562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00562");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) '0', (long) 'a', (int) (byte) 100, (int) (byte) 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        java.lang.Class<?> wildcardClass24 = booleanArray6.getClass();
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '4' + "'", char17 == '4');
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 97L + "'", long22 == 97L);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertNotNull(wildcardClass24);
    }

    @Test
    public void test00563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00563");
        int int1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToInt('1');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 8 + "'", int1 == 8);
    }

    @Test
    public void test00564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00564");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, 0, 2, (int) ' ', 52);
        short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) -1, (short) 100, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 35, byteArray2, 52, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 2 + "'", int12 == 2);
        org.junit.Assert.assertTrue("'" + short17 + "' != '" + (short) 100 + "'", short17 == (short) 100);
    }

    @Test
    public void test00565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00565");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) '8', 0, "hi!", 8, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 8 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00566");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 52, 10, "hi!", (int) '4', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 52 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00567");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        long long28 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray23, (int) (byte) 0, (long) 11, (int) (short) -1, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) 'a', (int) 'b', shortArray23, (int) (short) -1, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 11L + "'", long28 == 11L);
    }

    @Test
    public void test00568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00568");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("hi!", (-1), (short) 1, (int) ' ', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00569");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int21 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, (int) '#', (int) (short) 1, 100, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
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
    public void test00570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00570");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", 35, (int) '0', 52, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00571");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        // The following exception was thrown during execution in test generation
        try {
            char char10 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=10");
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
    public void test00572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00572");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", (int) '4', (byte) 10, (int) '2', (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00573");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, (int) 'd', "hi!", (int) (short) 0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00574");
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 0, (byte) 0 };
        // The following exception was thrown during execution in test generation
        try {
            short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 10, (short) (byte) 10, 0, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 0, (byte) 0 });
    }

    @Test
    public void test00575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00575");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '1', byteArray7, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray(0L, 10487362, byteArray23, (int) '1', (int) (byte) 10);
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
    }

    @Test
    public void test00576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00576");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 1, 52, "", (int) (byte) -1, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00577");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray((int) '4', 0, byteArray17, (int) (short) 0, (int) '5');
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
    public void test00578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00578");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.intToByteArray((int) '5', (int) (byte) 1, byteArray12, 0, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
    public void test00579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00579");
        byte[] byteArray2 = new byte[] {};
        byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray2, (int) (short) -1, (int) (byte) 0);
        long long10 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, 0, (long) (byte) -1, 0, (int) '0');
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID12 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray5, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + (-1L) + "'", long10 == (-1L));
    }

    @Test
    public void test00580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00580");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", 98, (byte) 0, 0, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 98 out of bounds for length 11");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00581");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(97L, 13, byteArray9, 10, (int) '1');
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
    }

    @Test
    public void test00582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00582");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] {};
        byte[] byteArray6 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray3, (int) (short) -1, (int) (byte) 0);
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, 0, (short) 10, (int) '4', (int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray14 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray6, 32, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) 10 + "'", short11 == (short) 10);
    }

    @Test
    public void test00583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00583");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray5, (-1), (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) (short) 10, intArray5, (int) ' ', (int) '#');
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
    public void test00584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00584");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, 35, "", (int) '#', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00585");
        byte[] byteArray0 = new byte[] {};
        short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        // The following exception was thrown during execution in test generation
        try {
            short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) '#', (short) 10, 0, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
    }

    @Test
    public void test00586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00586");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) 1, 100, "hi!", 52, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test00587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00587");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, 32, (short) (byte) 100, (int) (byte) 10, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00588");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('1');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 1, (int) '2', booleanArray3, (int) ' ', 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false, true });
    }

    @Test
    public void test00589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00589");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 10, 0, "", (int) '8', (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 56 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00590");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) '0', booleanArray5, (int) 'b', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short17 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray5, (int) 'b', (short) (byte) 10, 8, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
    }

    @Test
    public void test00591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00591");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit((int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 98");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00592");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) -1, 0, "", 97, (int) (short) -1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00593");
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot convert '#' to a hexadecimal digit");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00594");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, (int) (byte) 10, "hi!", 13, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00595");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short14 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) (byte) 100, (short) (byte) 0, 97, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '4' + "'", char9 == '4');
    }

    @Test
    public void test00596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00596");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        long long7 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, (int) 'd', 100L, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char9 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'b' + "'", char2 == 'b');
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
    }

    @Test
    public void test00597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00597");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, 8, 35L, (int) (byte) -1, (int) (byte) 10);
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
    public void test00598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00598");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, 10, (long) '4', (int) '8', 32);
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
    public void test00599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00599");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("hi!", 0, (-1), 97, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test00600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00600");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, 35, "h5000000000", (int) (short) 1, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00601");
        int int1 = org.apache.commons.lang3.Conversion.hexDigitToInt('a');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 10 + "'", int1 == 10);
    }

    @Test
    public void test00602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00602");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'd', byteArray4, (int) (short) -1, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
    }

    @Test
    public void test00603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00603");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 6");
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
    public void test00604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00604");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00605");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, 10, "hi!", 0, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00606");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray5, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, (int) '5', (byte) 100, 10487362, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
    }

    @Test
    public void test00607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00607");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", 0, (int) ' ', (int) (byte) 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
    }

    @Test
    public void test00608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00608");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 100, 10487362, booleanArray10, (int) (short) -1, (int) 'd');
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
    }

    @Test
    public void test00609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00609");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", (int) '1', (short) (byte) 100, 0, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 49 out of bounds for length 11");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00610");
        int[] intArray9 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray9, 11, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray20 = org.apache.commons.lang3.Conversion.longToIntArray((long) 13, (int) (short) 10, intArray17, (int) '4', (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 0L + "'", long14 == 0L);
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test00611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00611");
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
            boolean[] booleanArray35 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 10, (int) (short) 100, booleanArray12, (int) 'b', (int) (short) 100);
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
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '0' + "'", char31 == '0');
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '0' + "'", char32 == '0');
    }

    @Test
    public void test00612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00612");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", (-1), (byte) 100, 35, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00613");
        int[] intArray3 = new int[] { '5' };
        int[] intArray6 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray3, (-1), (-1));
        java.lang.Class<?> wildcardClass7 = intArray6.getClass();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new int[] { 53 });
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 53 });
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test00614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00614");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 1, (int) (byte) -1, "hi!", 11, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00615");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char9 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char11 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 11 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '4' + "'", char9 == '4');
    }

    @Test
    public void test00616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00616");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0((int) (short) 10);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '5' + "'", char1 == '5');
    }

    @Test
    public void test00617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00617");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit((int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 56");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00618");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray10, (int) (short) 1, (int) (short) -1);
        long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray21, (int) (byte) 0, (long) 11, (int) (short) -1, 0);
        java.lang.Class<?> wildcardClass27 = shortArray21.getClass();
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 10L + "'", long18 == 10L);
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long26 + "' != '" + 11L + "'", long26 == 11L);
        org.junit.Assert.assertNotNull(wildcardClass27);
    }

    @Test
    public void test00619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00619");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 52 out of bounds for length 6");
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
    }

    @Test
    public void test00620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00620");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 0);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte34 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) (byte) 10, (byte) 100, 32, (int) '1');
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
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '4' + "'", char29 == '4');
    }

    @Test
    public void test00621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00621");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00622");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray8, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 0, 97, byteArray19, (int) 'a', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
    public void test00623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00623");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit((int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 48");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00624");
        byte[] byteArray4 = new byte[] { (byte) -1, (byte) 100 };
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, 32, byteArray4, (int) 'b', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) -1, (byte) 100 });
    }

    @Test
    public void test00625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00625");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(10, (int) '2', "hi!", (int) '0', 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test00626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00626");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char22 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, (int) (short) 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10, 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray10, 5, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) 1, (int) (byte) 0, booleanArray27, 5, (int) '2');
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
    }

    @Test
    public void test00627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00627");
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
            byte byte38 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray32, 0, (byte) 0, 5, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
    public void test00628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00628");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) (byte) 0, booleanArray29, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char34 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 6");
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
    public void test00629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00629");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 100, (long) '#', (int) (byte) -1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray((long) 'a', (-1), byteArray4, (int) '1', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 35L + "'", long14 == 35L);
    }

    @Test
    public void test00630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00630");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray0, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00631");
        byte[] byteArray2 = new byte[] {};
        byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray2, (int) (short) -1, (int) (byte) 0);
        long long10 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, 13, (long) '5', (int) '#', (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 100L + "'", long10 == 100L);
    }

    @Test
    public void test00632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00632");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) '2', (byte) 1, 0, (int) (byte) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 4);
        // The following exception was thrown during execution in test generation
        try {
            char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 53 out of bounds for length 6");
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
    public void test00633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00633");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 11, (byte) 10, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long19 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray7, 2, (long) (byte) 100, 5, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 4 out of bounds for length 4");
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
    public void test00634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00634");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            int int23 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, 100, (int) 'b', (int) '2', (int) (byte) 1);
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
    }

    @Test
    public void test00635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00635");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", (int) '8', 11, (int) (short) -1, (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 11 + "'", int5 == 11);
    }

    @Test
    public void test00636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00636");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long37 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray32, (int) '2', (long) 4, 0, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 50 out of bounds for length 6");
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
    public void test00637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00637");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray7, 11, (byte) 10, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int19 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray7, (int) (byte) 0, 32, (int) (byte) -1, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 4 out of bounds for length 4");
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
    public void test00638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00638");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(0L, 10487362, "hi!", 52, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00639");
        byte[] byteArray2 = new byte[] {};
        byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray2, (int) (short) -1, (int) (byte) 0);
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, 0, (short) 10, (int) '4', (int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) '#', (short) (byte) 0, (int) '2', 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) 10 + "'", short10 == (short) 10);
    }

    @Test
    public void test00640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00640");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            short short17 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, 5, (short) 1, (int) (short) -1, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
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
    }

    @Test
    public void test00641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00641");
        byte[] byteArray0 = new byte[] {};
        short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray0, 0, 2, (int) ' ', 52);
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (byte) -1, (short) 100, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID17 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray0, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) 100 + "'", short15 == (short) 100);
    }

    @Test
    public void test00642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00642");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray27);
        // The following exception was thrown during execution in test generation
        try {
            short short33 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray27, (int) '4', (short) (byte) -1, (int) (short) 10, (int) '0');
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
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
    }

    @Test
    public void test00643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00643");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(0L, (int) '2', "", (int) (byte) 1, (int) (short) -1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00644");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -1, (int) '0', "h5000000000", 100, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00645");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, (int) '#', "h5000000000", (int) '2', (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00646");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] {};
        short short8 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray3, 52, (int) (byte) 0);
        long long21 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray3, (int) (short) 100, (long) '1', 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray3, 98, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) -1 + "'", short8 == (short) -1);
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) 0 + "'", short13 == (short) 0);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertTrue("'" + long21 + "' != '" + 49L + "'", long21 == 49L);
    }

    @Test
    public void test00647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00647");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("hi!", (int) (byte) 1, (int) '1', 52, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00648");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 32, booleanArray5, (int) 'a', 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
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
    public void test00649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00649");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigit(13);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'd' + "'", char1 == 'd');
    }

    @Test
    public void test00650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00650");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray17, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short25 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray17, 52, (short) -1, 10487362, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test00651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00651");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit(97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00652");
        int[] intArray7 = new int[] { '1', (short) 0, 52, '1', 11 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 98, (long) 'a', 32, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) -1, (int) (short) 10, intArray7, (int) (byte) 100, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 49, 0, 52, 49, 11 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 97L + "'", long12 == 97L);
    }

    @Test
    public void test00653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00653");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        byte byte18 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) '2', (byte) 1, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short23 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, 4, (short) 10, 11, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + byte18 + "' != '" + (byte) 1 + "'", byte18 == (byte) 1);
    }

    @Test
    public void test00654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00654");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] { (byte) 10, (byte) 0 };
        int int8 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray3, (int) (byte) 10, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
    }

    @Test
    public void test00655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00655");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray(98, 8, byteArray7, 2, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
    public void test00656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00656");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray9, 11, (byte) 10, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.longToBinary(8L, (int) '4', booleanArray9, (int) (short) 1, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 4 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, false, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte14 + "' != '" + (byte) 10 + "'", byte14 == (byte) 10);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '4' + "'", char16 == '4');
    }

    @Test
    public void test00657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00657");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", (int) '4', (byte) 1, (int) (short) 10, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00658");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, (int) (short) 10, "", 100, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00659");
        boolean[] booleanArray3 = new boolean[] { true, true, true };
        // The following exception was thrown during execution in test generation
        try {
            int int8 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray3, 5, 35, 100, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, true });
    }

    @Test
    public void test00660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00660");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(1L, (int) '4', "hi!", (int) (short) 1, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00661");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", 0, (byte) 0, (int) 'b', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00662");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00663");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("hi!", 32, (-1L), (int) (short) 10, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00664");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", 8, (short) (byte) 10, (int) '#', (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00665");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", 52, (int) '4', (int) (byte) -1, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 52 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00666");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) 'b', (int) (byte) 1, "hi!", (int) (byte) 0, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00667");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("hi!", (int) (byte) 100, (short) (byte) -1, 52, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00668");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) (byte) 10, booleanArray5, (int) 'b', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, (int) 'b', booleanArray9, 100, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '4' + "'", char6 == '4');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
    }

    @Test
    public void test00669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00669");
        byte[] byteArray0 = new byte[] {};
        short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray0, 0, 2, (int) ' ', 52);
        // The following exception was thrown during execution in test generation
        try {
            short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, 13, (short) (byte) 100, (int) (byte) 1, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
    }

    @Test
    public void test00670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00670");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", (int) (byte) 1, (long) 10, 0, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00671");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray16, (int) '2', 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray16, (int) 'b', 0);
        short short27 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray16, (int) (byte) 1, (short) (byte) 100, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray16, 8, 0L, 10487362, 98);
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
    public void test00672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00672");
        short short5 = org.apache.commons.lang3.Conversion.hexToShort("hi!", (int) (byte) 1, (short) 1, (int) (byte) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 1 + "'", short5 == (short) 1);
    }

    @Test
    public void test00673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00673");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            byte byte24 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, (int) (byte) 100, (byte) -1, (int) (byte) 100, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
    }

    @Test
    public void test00674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00674");
        byte[] byteArray2 = new byte[] { (byte) 10, (byte) 0 };
        int int7 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray2, (int) (short) 100, (long) '#', (int) (byte) -1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short17 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) '1', (short) 0, (int) '2', 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 35L + "'", long12 == 35L);
    }

    @Test
    public void test00675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00675");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        int int16 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray8, 0, (int) 'b', 4, 2);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, 0, (long) (short) -1, 98, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
    public void test00676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00676");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", (int) '5', 13, 35, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00677");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0(100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00678");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("hi!", (int) '1', (long) 2, (int) '4', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00679");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) '1', (byte) 10, 97, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00680");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray(100, 32, byteArray6, 0, (int) 'b');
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
    public void test00681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00681");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", 5, (byte) -1, (int) (short) 0, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 5 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00682");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 10 };
        long long9 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.longToShortArray((long) '5', (int) '8', shortArray4, (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long17 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray4, (int) '5', (long) '4', (int) (short) 100, (int) 'a');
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
    public void test00683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00683");
        int[] intArray9 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray9, 11, (int) (byte) 0);
        int[] intArray20 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, (int) '2', intArray9, (int) (byte) -1, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) (short) 100, 10487362L, (int) (byte) 1, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test00684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00684");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('a');
        // The following exception was thrown during execution in test generation
        try {
            char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
    }

    @Test
    public void test00685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00685");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray8 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -1, 98, booleanArray3, (int) (byte) 1, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'd' + "'", char4 == 'd');
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'b' + "'", char5 == 'b');
    }

    @Test
    public void test00686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00686");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        long long28 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray23, (int) (byte) 0, (long) 11, (int) (short) -1, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray(13, 98, shortArray23, (int) ' ', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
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
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 11L + "'", long28 == 11L);
    }

    @Test
    public void test00687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00687");
        int[] intArray5 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        long long15 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, (int) '0', (long) 100, (int) '0', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, (int) (byte) 100, 17L, (int) (short) -1, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 0L + "'", long10 == 0L);
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 100L + "'", long15 == 100L);
    }

    @Test
    public void test00688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00688");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        long long20 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray8, 98, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short28 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray23, (int) (short) 100, (short) 0, (int) '5', (int) (short) 10);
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
    }

    @Test
    public void test00689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00689");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(10487362L, 52, "hi!", (int) (short) 100, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 100 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00690");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (byte) 0, (int) '2', "h5000000000", 1, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00691");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) (short) 100, (int) (byte) 100, "hi!", 10, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00692");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray0, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00693");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", (int) '4', (byte) 1, 11, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00694");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] { (byte) 10, (byte) 0 };
        int int8 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray3, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray16, (int) (short) -1, 10487362L, (int) '8', 4);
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
    public void test00695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00695");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", 8, (byte) -1, (int) '0', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00696");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray16 = org.apache.commons.lang3.Conversion.longToShortArray((long) (short) 0, (int) '8', shortArray13, (int) (short) 100, (int) '#');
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
    public void test00697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00697");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray12, 4, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, (int) (short) -1, (int) '5', (int) '#', 10487362);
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
    public void test00698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00698");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.shortToBinary((short) 100, 0, booleanArray2, (int) (short) 100, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00699");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 0, (long) (byte) -1, 0, (int) '0');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray((long) 10487362, 1, byteArray7, 8, 98);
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
    public void test00700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00700");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('2');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.longToBinary((long) 2, 0, booleanArray3, (int) (short) 1, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 4 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, true, false });
    }

    @Test
    public void test00701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00701");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0((int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 98");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00702");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) '1', shortArray12, 1, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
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
    public void test00703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00703");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray16 = org.apache.commons.lang3.Conversion.longToShortArray((long) 52, (int) ' ', shortArray13, (int) (short) 0, 35);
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
    public void test00704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00704");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", (int) (short) 100, (long) '8', (int) (short) -1, 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 56L + "'", long5 == 56L);
    }

    @Test
    public void test00705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00705");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        long long40 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray34, (int) (byte) 1, (long) '2', (int) (byte) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray43 = org.apache.commons.lang3.Conversion.intToBinary(5, 0, booleanArray34, (int) 'd', (int) (byte) 100);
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
        org.junit.Assert.assertTrue("'" + long40 + "' != '" + 50L + "'", long40 == 50L);
    }

    @Test
    public void test00706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00706");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            byte byte35 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 5, (byte) -1, (int) (byte) 10, 10487362);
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
    }

    @Test
    public void test00707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00707");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, (int) (short) 1, "hi!", 32, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00708");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray5, 0, (int) (short) 0);
        long long18 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, (int) (short) 10, 0L, 52, (int) (byte) -1);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray5, (int) '#', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray21, (int) (byte) 0, (int) (byte) 0, (int) (short) -1, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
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
    public void test00709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00709");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray5, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, 0, (int) '#', (int) '1', 10487362);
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
    public void test00710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00710");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=53");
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
    }

    @Test
    public void test00711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00711");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long27 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, 35, (long) (byte) -1, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, 8, byteArray4, (int) (byte) 10, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
    }

    @Test
    public void test00712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00712");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", 98, 10L, (int) (byte) 1, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00713");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) (byte) 1, (byte) -1, 10, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00714");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray5, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray11, 10, (long) 0, 8, 4);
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
    public void test00715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00715");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) '0', 13, shortArray10, 98, 100);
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

    @Test
    public void test00716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00716");
        boolean[] booleanArray2 = null;
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 100, (int) (short) 1, booleanArray2, (int) '1', 0);
        org.junit.Assert.assertNull(booleanArray5);
    }

    @Test
    public void test00717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00717");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char29 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        char char30 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            short short35 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray10, 11, (short) 100, 10487362, 11);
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
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '0' + "'", char29 == '0');
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '0' + "'", char30 == '0');
    }

    @Test
    public void test00718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00718");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", (int) (byte) 10, (short) 10, (int) '0', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00719");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte byte32 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 4, (byte) 10, (int) '8', 10487362);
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
    }

    @Test
    public void test00720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00720");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray14, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray((long) '2', 100, shortArray17, 0, (int) (short) -1);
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
    public void test00721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00721");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray5, 52, (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray(13, (int) 'b', byteArray21, 8, (int) 'a');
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
    public void test00722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00722");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(52, (int) '0', "hi!", 0, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00723");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", (int) (byte) 100, (long) 35, 98, 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 35L + "'", long5 == 35L);
    }

    @Test
    public void test00724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00724");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray2, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short20 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) '5', (short) (byte) 0, (int) '4', 8);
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
    }

    @Test
    public void test00725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00725");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 10, 8, byteArray2, 2, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 0 + "'", short12 == (short) 0);
    }

    @Test
    public void test00726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00726");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0(1);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '8' + "'", char1 == '8');
    }

    @Test
    public void test00727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00727");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) '2', (byte) -1, (int) '1', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00728");
        int[] intArray1 = new int[] { 52 };
        long long6 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray1, 98, (long) (byte) 100, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long11 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray1, 1, (long) 100, (int) (byte) 1, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 52 });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
    }

    @Test
    public void test00729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00729");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray26 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', (int) 'b', shortArray23, 5, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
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
    public void test00730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00730");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) ' ', (int) 'a', intArray8, (int) (byte) 1, 97);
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
    public void test00731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00731");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("hi!", 5, (long) (short) 100, 1, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 5 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00732");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray8, 10, (int) (short) -1);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        java.lang.Class<?> wildcardClass25 = booleanArray8.getClass();
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '2' + "'", char19 == '2');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '4' + "'", char20 == '4');
        org.junit.Assert.assertNotNull(booleanArray23);
        assertBooleanArrayEquals(booleanArray23, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test00733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00733");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("", 5, (long) (short) 10, (int) 'b', 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10L + "'", long5 == 10L);
    }

    @Test
    public void test00734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00734");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char15 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        byte byte20 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) '2', (byte) 1, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 100, (int) (short) 0, booleanArray8, (int) (short) 10, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '0' + "'", char15 == '0');
        org.junit.Assert.assertTrue("'" + byte20 + "' != '" + (byte) 1 + "'", byte20 == (byte) 1);
    }

    @Test
    public void test00735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00735");
        int[] intArray9 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray9, 11, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray20 = org.apache.commons.lang3.Conversion.longToIntArray(0L, 2, intArray9, (int) (byte) -1, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 0L + "'", long14 == 0L);
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] { 97, 10, 1, (-1), 100 });
    }

    @Test
    public void test00736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00736");
        int[] intArray1 = new int[] { (short) 100 };
        long long6 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray1, 0, (long) 10, (int) (byte) 10, (-1));
        java.lang.Class<?> wildcardClass7 = intArray1.getClass();
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 100 });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10L + "'", long6 == 10L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test00737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00737");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 97, (-1), intArray8, 32, (int) '1');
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
    public void test00738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00738");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, 0, (long) (byte) 1, (int) (short) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray8, (int) (short) -1, 8L, (int) '2', (int) '1');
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
    public void test00739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00739");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", 0, 35, 97, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00740");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray5, 52, (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray18, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray18, 11, (int) 'd');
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
    public void test00741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00741");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) (short) -1, (byte) 100, (int) '1', (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00742");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray16, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) 1, 0, byteArray16, (int) (short) 100, (int) (byte) 10);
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
    }

    @Test
    public void test00743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00743");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray0, (int) ' ', 49L, (int) '0', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00744");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray15 = org.apache.commons.lang3.Conversion.longToShortArray((long) 'd', 98, shortArray12, 98, 97);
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
    public void test00745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00745");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 4, (long) 53, (-1), (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00746");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray0, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00747");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray17, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short25 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray17, (int) '0', (short) (byte) 0, 100, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test00748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00748");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray3, (int) '8', (short) 1, (int) '4', 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3, 97);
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
    public void test00749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00749");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray5, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 53, (long) 0, (int) ' ', 100);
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
    public void test00750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00750");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray0, 0, (long) 'd', (int) (short) 10, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00751");
        int[] intArray5 = new int[] { '1', (short) 0, 52, '1', 11 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 98, (long) 'a', 32, (int) (byte) 0);
        java.lang.Class<?> wildcardClass11 = intArray5.getClass();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 49, 0, 52, 49, 11 });
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 97L + "'", long10 == 97L);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test00752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00752");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 100, 97, "h5000000000", (int) (short) 10, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00753");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        int int28 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (-1), (int) '4', 4, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int33 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, 4, 10, (int) '1', (int) (byte) -1);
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
    }

    @Test
    public void test00754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00754");
        short[] shortArray6 = new short[] { (byte) 1, (byte) -1, (short) 0, (short) 10 };
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray9 = org.apache.commons.lang3.Conversion.longToShortArray(35L, 100, shortArray6, 32, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) 1, (short) -1, (short) 0, (short) 10 });
    }

    @Test
    public void test00755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00755");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short32 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray27, (int) '2', (short) (byte) 1, 52, 10);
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
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { false, true, false, false, false, false });
    }

    @Test
    public void test00756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00756");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 52, (long) 10487362, (int) (short) -1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 13 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10487362L + "'", long6 == 10487362L);
    }

    @Test
    public void test00757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00757");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", 35, (byte) 100, 98, 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 100 + "'", byte5 == (byte) 100);
    }

    @Test
    public void test00758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00758");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 0, (long) (byte) 10, 11, (int) '2');
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) '1', byteArray7, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID17 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray7, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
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
    public void test00759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00759");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, (int) (short) 10, "hi!", (int) (short) 1, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00760");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, 97, (long) (short) 1, 52, 97);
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
    public void test00761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00761");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int17 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (-1), (int) '0', 97, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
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
    public void test00762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00762");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, 0, booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long12 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) (short) 1, (long) (byte) -1, 52, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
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
    public void test00763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00763");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, (int) (byte) 10, booleanArray3, (int) 'b', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray3, (int) (byte) -1, (byte) 10, 35, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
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
    public void test00764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00764");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("hi!", (int) (short) 100, (-1), 1, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00765");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", (int) (byte) 1, 5L, 98, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00766");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray17, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short25 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray17, 35, (short) 10, (int) (byte) 10, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test00767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00767");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", 0, (short) (byte) -1, 13, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00768");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=56");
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
    }

    @Test
    public void test00769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00769");
        boolean[] booleanArray4 = new boolean[] { true, false, true, true };
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray4);
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray4);
        int int11 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray4, (int) (byte) 10, (int) 'a', (int) (byte) 0, (-1));
        // The following exception was thrown during execution in test generation
        try {
            char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray4, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 10 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'd' + "'", char5 == 'd');
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + 'b' + "'", char6 == 'b');
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 97 + "'", int11 == 97);
    }

    @Test
    public void test00770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00770");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8, 0);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) -1, 0, booleanArray8, 5, (int) (short) 1);
        char char27 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=100");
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
    }

    @Test
    public void test00771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00771");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) (short) 1, (byte) -1, (int) 'b', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00772");
        short[] shortArray8 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray11 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray8, (int) ' ', (int) (byte) 0);
        long long16 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, 52, (long) 10, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray11, (int) (byte) 100, (long) (byte) 100, (int) (short) -1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 64");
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
    public void test00773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00773");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray7, (-1), (int) (short) 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray7, 1, (int) (byte) 0);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (byte) 10, booleanArray7, (int) (short) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray7, (int) '4', (long) (byte) -1, 100, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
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
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { false, true, false, false });
    }

    @Test
    public void test00774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00774");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.intToBinary(5, 98, booleanArray2, (int) '1', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00775");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 35 is not within array length 4");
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
    public void test00776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00776");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.longToBinary((long) '2', 100, booleanArray3, (int) (byte) 1, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '4' + "'", char4 == '4');
    }

    @Test
    public void test00777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00777");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3);
        long long9 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, (int) 'd', 100L, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 98, booleanArray3, (int) '5', (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'b' + "'", char4 == 'b');
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
    }

    @Test
    public void test00778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00778");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -1, 10, "h5000000000", (int) (byte) 100, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 100 out of bounds for length 11");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00779");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray12, 4, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray20, 97, (int) (short) 10, (int) ' ', (int) '#');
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
    public void test00780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00780");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            char char26 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 10 is not within array length 6");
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
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '4' + "'", char23 == '4');
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '0' + "'", char24 == '0');
    }

    @Test
    public void test00781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00781");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.intToBinary(2, 10, booleanArray5, 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int17 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) '8', 35, (int) (byte) 1, (int) 'a');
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
    }

    @Test
    public void test00782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00782");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        int int18 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray10, 0, (int) 'b', 4, 2);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray21 = org.apache.commons.lang3.Conversion.intToShortArray(13, 8, shortArray10, 10487362, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10487362 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10487362 + "'", int18 == 10487362);
    }

    @Test
    public void test00783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00783");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray19 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray10, (int) 'b', (int) (byte) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary((long) (short) 1, (int) (short) 1, booleanArray10, 11, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 11 out of bounds for length 6");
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
    }

    @Test
    public void test00784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00784");
        int[] intArray9 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long14 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray9, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        int[] intArray17 = org.apache.commons.lang3.Conversion.longToIntArray((long) 2, 10, intArray9, 11, (int) (byte) 0);
        int[] intArray20 = org.apache.commons.lang3.Conversion.longToIntArray((long) (short) 10, (int) ' ', intArray9, 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray20, (int) 'a', (long) 11, (int) ' ', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test00785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00785");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) (short) -1, byteArray9, 32, 11);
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
    public void test00786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00786");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long17 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray12, (int) (short) 1, (long) (short) 0, (int) (short) 100, (int) (byte) 1);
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
    }

    @Test
    public void test00787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00787");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", (int) (byte) 10, (long) '1', 10, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 10 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00788");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) '1', 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.shortToByteArray((short) -1, (int) '1', byteArray5, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, 97, 8, 0, (int) 'd');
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
    public void test00789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00789");
        int[] intArray7 = new int[] { (short) 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray7, (-1), (int) (short) -1);
        long long20 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        int[] intArray23 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) 0, 10487362, intArray7, (int) '8', 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray26 = org.apache.commons.lang3.Conversion.longToIntArray((long) 5, (int) (short) 100, intArray7, 5, (int) (short) 100);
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
    }

    @Test
    public void test00790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00790");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray15 = org.apache.commons.lang3.Conversion.longToShortArray(11L, (int) (short) -1, shortArray4, (int) (byte) 0, (int) ' ');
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
    public void test00791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00791");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", 2, (long) (byte) 100, (int) (byte) 1, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00792");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(32, (int) '#', "h5000000000", (int) '0', 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00793");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10, (int) (byte) 1);
        boolean[] booleanArray30 = org.apache.commons.lang3.Conversion.longToBinary((long) 'a', 11, booleanArray10, 0, (int) (short) 0);
        java.lang.Class<?> wildcardClass31 = booleanArray30.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test00794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00794");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            short short23 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, 97, (short) (byte) 0, 0, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '2' + "'", char17 == '2');
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '4' + "'", char18 == '4');
    }

    @Test
    public void test00795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00795");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray2, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, 32, 5, 98, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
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
    public void test00796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00796");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.longToBinary(0L, (int) (short) 10, booleanArray2, 32, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot store to byte/boolean array because \"dst\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00797");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 1, (int) ' ', "", (int) (byte) 10, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00798");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 0, (int) (byte) -1, "hi!", (int) (short) 10, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00799");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", 35, (byte) 100, (int) (short) 1, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00800");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray0, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00801");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", 53, 10487362L, (int) (short) 100, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00802");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray5, (int) (byte) 100, 0);
        boolean[] booleanArray12 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray5, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=1");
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
    public void test00803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00803");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) -1, (int) 'b', "hi!", (int) (byte) 0, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00804");
        byte[] byteArray2 = new byte[] {};
        byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray2, (int) (short) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, 10, 35, (int) (short) 10, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
    }

    @Test
    public void test00805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00805");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", (int) '4', (short) (byte) 1, 4, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00806");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, (int) 'b', "h5000000000", 53, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00807");
        int[] intArray5 = new int[] { (short) 100 };
        long long10 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, 0, (long) 10, (int) (byte) 10, (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'd', (int) (byte) 0, intArray5, (-1), (int) (short) -1);
        long long18 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray5, (int) (short) 100, (long) (short) 100, (int) (short) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray((long) 100, (int) 'b', intArray5, 1, (int) 'b');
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
    public void test00808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00808");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, (int) (byte) 1, booleanArray2, (int) 'a', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot store to byte/boolean array because \"dst\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00809");
        short[] shortArray7 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long12 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray7, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray7, 5, (int) 'b', 35, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 1L + "'", long12 == 1L);
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) -1, (short) 100, (short) 100, (short) 1, (short) 10 });
    }

    @Test
    public void test00810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00810");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray8, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            char char25 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 48 is not within array length 6");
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
    public void test00811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00811");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray7);
        java.lang.Class<?> wildcardClass9 = booleanArray7.getClass();
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char8 + "' != '" + '4' + "'", char8 == '4');
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test00812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00812");
        boolean[] booleanArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray0, 0, (byte) 100, (int) (byte) 0, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00813");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", (int) 'd', (byte) 100, (int) '8', (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00814");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(0L, (int) '4', "", (int) (short) -1, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00815");
        short[] shortArray2 = new short[] { (byte) -1, (byte) 10 };
        long long7 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray2, (int) 'b', (long) 1, (int) (byte) 10, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray2, (int) '5', (long) (byte) 0, (int) '8', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray2, (int) (byte) 100, (int) 'd', 0, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] { (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1L + "'", long7 == 1L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 0L + "'", long12 == 0L);
    }

    @Test
    public void test00816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00816");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray14, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray((long) 2, (int) 'd', shortArray14, (int) '5', (int) '2');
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
    public void test00817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00817");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        char char14 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (short) 10, booleanArray8, (int) 'b', (int) (byte) 0);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, 5);
        // The following exception was thrown during execution in test generation
        try {
            char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=5");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '4' + "'", char14 == '4');
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '0' + "'", char20 == '0');
    }

    @Test
    public void test00818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00818");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray10, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 32, byteArray10, (int) (byte) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray(1L, (int) (short) -1, byteArray24, 0, (int) (byte) 10);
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
    public void test00819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00819");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray5, 52, (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray18, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray18, (int) (byte) 1, 100);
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
    public void test00820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00820");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 52, (long) 10487362, (int) (short) -1, (int) (short) -1);
        char char7 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            short short12 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray1, 97, (short) 100, (int) '#', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10487362L + "'", long6 == 10487362L);
        org.junit.Assert.assertTrue("'" + char7 + "' != '" + 'b' + "'", char7 == 'b');
    }

    @Test
    public void test00821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00821");
        byte[] byteArray2 = new byte[] {};
        short short7 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray15 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray2, 52, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID17 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray2, (int) 'd');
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
    public void test00822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00822");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit((int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00823");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) (byte) 100, (byte) 0, 10, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00824");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 13 is not within array length 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
    }

    @Test
    public void test00825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00825");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char18 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, (int) (short) 0);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '0' + "'", char18 == '0');
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '2' + "'", char20 == '2');
    }

    @Test
    public void test00826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00826");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.longToBinary(1L, (int) '2', booleanArray8, (int) '1', 0);
        char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char26 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int31 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, 2, (int) (byte) 10, (int) '8', 5);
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
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '2' + "'", char24 == '2');
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '4' + "'", char26 == '4');
    }

    @Test
    public void test00827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00827");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 32, (long) 4, 98, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long11 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 13, 0L, 2, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 13 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 4L + "'", long6 == 4L);
    }

    @Test
    public void test00828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00828");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char20 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8, (int) (short) 0);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 10, (int) (byte) 0, booleanArray8, 10487362, 98);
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
    }

    @Test
    public void test00829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00829");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", (int) '#', (long) 1, (int) (short) 1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00830");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('a');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 10, (int) '8', booleanArray3, (int) '5', 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
    }

    @Test
    public void test00831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00831");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('b');
        long long8 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray3, 52, (long) 10487362, (int) (short) -1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.longToBinary((long) 10, (int) (short) -1, booleanArray3, (int) (byte) 100, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10487362L + "'", long8 == 10487362L);
    }

    @Test
    public void test00832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00832");
        boolean[] booleanArray0 = new boolean[] {};
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray0, (int) '2', (byte) 100, (int) '2', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
    }

    @Test
    public void test00833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00833");
        java.util.UUID uUID2 = null;
        byte[] byteArray5 = new byte[] {};
        short short10 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray5, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray5, 52, (int) (byte) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID2, byteArray5, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 0, (int) '8', byteArray5, 32, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
    public void test00834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00834");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, (int) '#', "hi!", (int) (byte) -1, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00835");
        short[] shortArray9 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long14 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray9, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray17 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray9, (int) 'd', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray20 = org.apache.commons.lang3.Conversion.longToShortArray((long) (short) 10, 5, shortArray9, (int) (byte) 1, (int) 'a');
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
    public void test00836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00836");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 'b', (int) 'b', "hi!", 0, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00837");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        short[] shortArray18 = org.apache.commons.lang3.Conversion.longToShortArray(97L, (int) '#', shortArray15, (int) '1', (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) 8, 52, shortArray15, (int) (short) 10, (int) (short) 10);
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
    public void test00838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00838");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0(8);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '1' + "'", char1 == '1');
    }

    @Test
    public void test00839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00839");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", 0, (long) 13, 10487362, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00840");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(0L, 13, "h5000000000", 52, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00841");
        byte[] byteArray4 = new byte[] {};
        short short9 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short14 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray4, 52, (int) (byte) 0);
        short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long27 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, 35, (long) (byte) -1, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 1, (int) 'a', byteArray4, (int) '2', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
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
    }

    @Test
    public void test00842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00842");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 53, (long) 97, 10, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00843");
        byte[] byteArray0 = new byte[] {};
        short short5 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray0, 0, 2, (int) ' ', 52);
        short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray0, (int) (byte) -1, (short) 100, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long20 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 10487362, (long) '5', 97, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) 100 + "'", short15 == (short) 100);
    }

    @Test
    public void test00844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00844");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        char char29 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12, (int) (byte) 1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.intToBinary((int) 'a', (int) '8', booleanArray12, (int) 'b', (int) (short) 0);
        byte byte37 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, (int) 'd', (byte) 0, (int) (short) 10, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray40 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) -1, 13, booleanArray12, 10487362, (int) '4');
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
        org.junit.Assert.assertTrue("'" + byte37 + "' != '" + (byte) 0 + "'", byte37 == (byte) 0);
    }

    @Test
    public void test00845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00845");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray7, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short15 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (-1), (short) 100, 100, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test00846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00846");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray12, (int) (short) 100, 0);
        int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) (short) 0, (int) 'a', 35, (int) '8');
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) (byte) -1, (int) '1', (int) (short) 1, 11);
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
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 97 + "'", int20 == 97);
    }

    @Test
    public void test00847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00847");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        long long24 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, (int) '0', (long) 'a', (int) (byte) 100, (int) (byte) 0);
        long long29 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray8, 1, (long) 'a', 1, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.intToBinary(0, (int) 'b', booleanArray8, (int) '#', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 1 + "'", byte13 == (byte) 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '4' + "'", char19 == '4');
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 97L + "'", long24 == 97L);
        org.junit.Assert.assertTrue("'" + long29 + "' != '" + 97L + "'", long29 == 97L);
    }

    @Test
    public void test00848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00848");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0(4);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '2' + "'", char1 == '2');
    }

    @Test
    public void test00849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00849");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("hi!", 11, (long) (short) 1, 52, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00850");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray3);
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray3, (-1), (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte12 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray3, (int) (short) 0, (byte) -1, 8, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + '2' + "'", char4 == '2');
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, false });
    }

    @Test
    public void test00851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00851");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] { (byte) 10, (byte) 0 };
        int int8 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray3, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            int int21 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, 4, (int) '2', (int) '5', 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 32");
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
    public void test00852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00852");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 0 };
        int int9 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray4, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray4, 0, (int) (short) 0);
        long long17 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray4, (int) (short) 10, 0L, 52, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray4, 2, (short) -1, 10, (int) (short) 10);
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
    }

    @Test
    public void test00853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00853");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray9, (-1), (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.intToByteArray((int) '5', (int) (short) 1, byteArray9, (int) ' ', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test00854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00854");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", (int) '4', (long) 10, 13, (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00855");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 1, 11, "hi!", (int) (byte) 1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00856");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("", (int) (byte) -1, (short) 0, (int) 'b', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00857");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray38 = org.apache.commons.lang3.Conversion.intToBinary((int) (short) -1, 98, booleanArray34, 35, 97);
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
    }

    @Test
    public void test00858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00858");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0((int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00859");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray12, 4, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray20, (int) 'a', 35L, (int) (short) 10, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
    public void test00860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00860");
        java.util.UUID uUID0 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 0 };
        int int10 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray5, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray13 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray5, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray5, (int) '#', 5);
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
    public void test00861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00861");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 10, 2, "", 52, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00862");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        long long12 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray7, 0, (long) (byte) -1, 0, (int) '0');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.longToByteArray(11L, 0, byteArray7, 2, 52);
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
    public void test00863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00863");
        java.util.UUID uUID0 = null;
        byte[] byteArray9 = new byte[] { (byte) 10, (byte) 0 };
        int int14 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray9, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray9, 0, (int) (short) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray17, (int) '2', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 4, byteArray17, (int) 'b', 0);
        short short28 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray17, (int) (byte) 1, (short) (byte) 100, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray17, 4, 52);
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
        org.junit.Assert.assertTrue("'" + short28 + "' != '" + (short) 100 + "'", short28 == (short) 100);
    }

    @Test
    public void test00864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00864");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) (byte) -1, booleanArray3, 1, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, false, true });
    }

    @Test
    public void test00865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00865");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0((int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 56");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00866");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 10, (int) (byte) 0, "", (int) (short) 1, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00867");
        int[] intArray7 = new int[] { 'a', (short) 10, (byte) 1, (-1), 100 };
        long long12 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray7, (int) 'a', 0L, (int) ' ', (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) (byte) -1, 4, intArray7, (int) (byte) -1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nInts - 1) * 32 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 97, 10, 1, (-1), 100 });
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 0L + "'", long12 == 0L);
    }

    @Test
    public void test00868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00868");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigitMsb0((int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00869");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, 10, "", 52, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00870");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray3, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 98 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
    }

    @Test
    public void test00871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00871");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10, 5);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray10, (int) (byte) 100, (long) (short) 100, 0, (-1));
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, 98, booleanArray10, 98, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, 98, booleanArray10, 4, (int) 'd');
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
    }

    @Test
    public void test00872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00872");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) (short) -1, (byte) 0, 32, 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 0 + "'", byte5 == (byte) 0);
    }

    @Test
    public void test00873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00873");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", (int) '8', 8L, 4, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 56 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00874");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        char char35 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        long long40 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray34, (int) (byte) 1, (long) '2', (int) (byte) -1, (int) (byte) 0);
        char char41 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray34);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray44 = org.apache.commons.lang3.Conversion.longToBinary(17L, (int) '8', booleanArray34, (int) (short) -1, 10);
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
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
        org.junit.Assert.assertTrue("'" + long40 + "' != '" + 50L + "'", long40 == 50L);
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '2' + "'", char41 == '2');
    }

    @Test
    public void test00875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00875");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", (int) (short) 100, (byte) 0, 35, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00876");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray14, 4, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray25 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 10, 11, shortArray14, (int) 'b', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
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
    public void test00877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00877");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) '5', (byte) 10, 53, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00878");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] { (byte) 10, (byte) 0 };
        int int8 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray3, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray3, (int) '1', 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray16, 1, (long) (byte) 100, 4, 100);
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
    public void test00879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00879");
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, (int) (byte) 1, byteArray2, 32, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00880");
        java.util.UUID uUID0 = null;
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray1, 4, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.util.UUID.getMostSignificantBits()\" because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00881");
        int[] intArray3 = new int[] { '5' };
        int[] intArray6 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray3, (-1), (-1));
        // The following exception was thrown during execution in test generation
        try {
            long long11 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray3, (int) (short) -1, (long) 32, 100, (int) '4');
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
    public void test00882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00882");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] {};
        short short8 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short13 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray3, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray3, 52, (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray3, (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray19, (int) '8', (short) -1, 35, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test00883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00883");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", (int) (short) -1, (long) '#', 0, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00884");
        boolean[] booleanArray7 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray7);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.intToBinary(0, 2, booleanArray7, (int) (byte) 100, 0);
        boolean[] booleanArray14 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 100, 10487362, booleanArray7, 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, (int) ' ', booleanArray14, (int) (byte) 10, 53);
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
    }

    @Test
    public void test00885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00885");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(0, 2, "h5000000000", (int) '1', 4);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 49 out of bounds for length 11");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00886");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray8, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 32, byteArray8, (int) (byte) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            short short27 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray22, 0, (short) 10, (int) ' ', (int) (byte) 100);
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
    }

    @Test
    public void test00887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00887");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("hi!", (int) ' ', (long) '4', (int) 'd', 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00888");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) ' ', (int) (byte) 0, "hi!", (int) '#', 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test00889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00889");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('d');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            char char4 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'b' + "'", char2 == 'b');
    }

    @Test
    public void test00890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00890");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        // The following exception was thrown during execution in test generation
        try {
            char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=2");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, true, false });
    }

    @Test
    public void test00891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00891");
        java.util.UUID uUID0 = null;
        byte[] byteArray3 = new byte[] {};
        byte[] byteArray6 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray3, (int) (short) -1, (int) (byte) 0);
        long long11 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        long long16 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, (int) 'b', 0L, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray19 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray6, (int) '2', (int) 'd');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBytes > 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 100L + "'", long11 == 100L);
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 0L + "'", long16 == 0L);
    }

    @Test
    public void test00892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00892");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray14, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            short short22 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray14, (int) '#', (short) 0, (int) (short) 1, 5);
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
    public void test00893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00893");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray9, 11, (byte) 10, 5, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray17 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) '#', booleanArray9, (int) (short) 1, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + char6 + "' != '" + '2' + "'", char6 == '2');
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, false, false });
        org.junit.Assert.assertTrue("'" + byte14 + "' != '" + (byte) 10 + "'", byte14 == (byte) 10);
    }

    @Test
    public void test00894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00894");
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
            boolean[] booleanArray41 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 1, (int) '1', booleanArray32, 10, 8);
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
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '4' + "'", char27 == '4');
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '8' + "'", char29 == '8');
        org.junit.Assert.assertNotNull(booleanArray32);
        assertBooleanArrayEquals(booleanArray32, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '0' + "'", char33 == '0');
        org.junit.Assert.assertTrue("'" + byte38 + "' != '" + (byte) 0 + "'", byte38 == (byte) 0);
    }

    @Test
    public void test00895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00895");
        long long5 = org.apache.commons.lang3.Conversion.hexToLong("h5000000000", (int) (byte) 1, 50L, (int) '2', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 50L + "'", long5 == 50L);
    }

    @Test
    public void test00896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00896");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("hi!", 11, (int) (short) 1, (int) 'd', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00897");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) '4', (int) '#', intArray5, (int) (short) -1, (int) (short) 0);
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
    public void test00898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00898");
        char char1 = org.apache.commons.lang3.Conversion.intToHexDigit(11);
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'b' + "'", char1 == 'b');
    }

    @Test
    public void test00899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00899");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            int int8 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray1, 35, (int) '2', 52, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'd' + "'", char2 == 'd');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + 'b' + "'", char3 == 'b');
    }

    @Test
    public void test00900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00900");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 10, 52, "", (int) '8', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00901");
        byte[] byteArray6 = new byte[] {};
        byte[] byteArray9 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray6, (int) (short) -1, (int) (byte) 0);
        long long14 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray9, 0, (long) (byte) 10, 11, (int) '2');
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, (int) '1', byteArray9, 0, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 100, byteArray17, (int) '8', 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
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
    public void test00902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00902");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '1', 4, "", 4, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00903");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", (int) '0', 8, 11, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00904");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray8, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 32, byteArray8, (int) (byte) 1, 0);
        java.lang.Class<?> wildcardClass23 = byteArray8.getClass();
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertNotNull(wildcardClass23);
    }

    @Test
    public void test00905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00905");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, 35, booleanArray3, 97, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray3, (int) (byte) -1, (byte) -1, 0, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
    }

    @Test
    public void test00906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00906");
        short[] shortArray5 = new short[] { (short) 10, (byte) -1, (short) 1 };
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray8 = org.apache.commons.lang3.Conversion.longToShortArray((-1L), 52, shortArray5, (int) (byte) 100, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) 10, (short) -1, (short) 1 });
    }

    @Test
    public void test00907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00907");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        byte[] byteArray17 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray6, (int) (byte) 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long22 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray17, (int) 'd', (long) (byte) 1, (int) (short) 1, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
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
    public void test00908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00908");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 0 };
        int int11 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray14 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray6, 0, (int) (short) 0);
        long long19 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, (int) (short) 10, 0L, 52, (int) (byte) -1);
        int int24 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray6, 11, 4, (int) '4', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray27 = org.apache.commons.lang3.Conversion.intToByteArray((int) (byte) 1, (int) '2', byteArray6, 53, (int) ' ');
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
    public void test00909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00909");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        short short24 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 10, (short) 0, (int) ' ', (int) (byte) 0);
        long long29 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray6, 35, (long) (byte) -1, (int) ' ', 0);
        byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 10, 10, byteArray6, 10, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray35 = org.apache.commons.lang3.Conversion.longToByteArray((long) (-1), 4, byteArray6, 52, (int) (short) 10);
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
    public void test00910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00910");
        short[] shortArray0 = new short[] {};
        int int5 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int10 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray0, 53, (int) 'b', (int) 'd', 53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
    }

    @Test
    public void test00911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00911");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", 52, (byte) 1, (int) (short) -1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 1 + "'", byte5 == (byte) 1);
    }

    @Test
    public void test00912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00912");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("", (int) (byte) 100, (byte) 10, (int) '0', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00913");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", (int) '0', (byte) 100, (int) (byte) 100, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00914");
        boolean[] booleanArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.longToBinary((long) 1, (int) '0', booleanArray2, 0, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot store to byte/boolean array because \"dst\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00915");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray20 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray12, 4, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, 13, (int) '8', (int) '2', (int) 'b');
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
    public void test00916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00916");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray26 = org.apache.commons.lang3.Conversion.longToByteArray(10487362L, 2, byteArray7, (int) '4', 53);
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
    }

    @Test
    public void test00917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00917");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("", (int) '5', (int) '#', 10, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 53 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00918");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray10, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.byteToBinary((byte) -1, 52, booleanArray10, (int) '2', 100);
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
    public void test00919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00919");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            char char27 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=32");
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
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '8' + "'", char25 == '8');
    }

    @Test
    public void test00920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00920");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        char char12 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            char char15 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 4");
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
    public void test00921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00921");
        short[] shortArray10 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray13 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray10, (int) ' ', (int) (byte) 0);
        long long18 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray21 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray10, (int) (short) 1, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            long long26 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray10, 52, 35L, (int) '4', (int) ' ');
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
    public void test00922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00922");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.Conversion.intToHexDigit((int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nibble value not between 0 and 15: 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00923");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray26, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 0, (int) '4', byteArray29, (int) 'b', (int) '1');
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
    public void test00924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00924");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 0, 0, "hi!", 2, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test00925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00925");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("hi!", 100, (short) 1, 10487362, (int) 'b');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00926");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('2');
        // The following exception was thrown during execution in test generation
        try {
            char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10487362 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, true, false });
    }

    @Test
    public void test00927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00927");
        int int5 = org.apache.commons.lang3.Conversion.hexToInt("h5000000000", (int) (byte) 10, (int) (byte) 10, (int) (byte) 0, 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test00928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00928");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, (int) (byte) 1, "", (int) 'd', 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00929");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        char char14 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            short short19 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray6, 8, (short) -1, 13, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '0' + "'", char14 == '0');
    }

    @Test
    public void test00930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00930");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex(0L, 52, "h5000000000", (-1), 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h5000000000" + "'", str5, "h5000000000");
    }

    @Test
    public void test00931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00931");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray18, (int) 'a', (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray24, 13, (int) (short) -1);
        int int32 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray24, 0, (int) ' ', 97, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long37 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray24, 10487362, 35L, (int) (short) 0, 98);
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
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 32 + "'", int32 == 32);
    }

    @Test
    public void test00932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00932");
        boolean[] booleanArray14 = new boolean[] { false, true, false, false, false, false };
        byte byte19 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray14, 1, (byte) 1, 5, 0);
        int int24 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray14, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray14);
        boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray14, (int) '1', 0);
        boolean[] booleanArray31 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray14, 52, (int) (byte) -1);
        boolean[] booleanArray34 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray31, (int) (short) 100, 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray37 = org.apache.commons.lang3.Conversion.shortToBinary((short) 1, 100, booleanArray31, (int) (short) -1, 13);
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
    }

    @Test
    public void test00933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00933");
        int[] intArray9 = new int[] { '5' };
        int[] intArray12 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray9, (-1), (-1));
        int[] intArray15 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray9, (int) (short) 1, 0);
        int[] intArray18 = org.apache.commons.lang3.Conversion.longToIntArray((long) '8', (int) '4', intArray15, (int) (byte) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray21 = org.apache.commons.lang3.Conversion.longToIntArray(11L, (int) '5', intArray18, (int) 'a', 4);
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
    public void test00934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00934");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("hi!", 0, (long) 10, (int) '4', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot convert 'h' to a hexadecimal digit");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00935");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('8');
        char char2 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            long long7 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 98, (long) 35, (int) 'b', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '1' + "'", char2 == '1');
    }

    @Test
    public void test00936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00936");
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) 0 };
        int int15 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray18 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray10, 0, (int) (short) 0);
        byte[] byteArray21 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray18, (int) '2', 0);
        byte[] byteArray24 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray18, (int) 'a', (int) (byte) 0);
        byte[] byteArray27 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray24, 13, (int) (short) -1);
        long long32 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray27, (int) '4', (long) (byte) 100, (int) '4', (int) (byte) -1);
        int int37 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray27, 13, 10487362, 32, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long42 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray27, (int) (short) 1, (long) (byte) 1, (int) ' ', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 2 out of bounds for length 2");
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
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 100L + "'", long32 == 100L);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 10487362 + "'", int37 == 10487362);
    }

    @Test
    public void test00937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00937");
        byte[] byteArray6 = new byte[] {};
        short short11 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (short) 0, (short) (byte) -1, (int) '4', (int) '1');
        short short16 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray6, (int) (byte) 1, (short) 0, 0, 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) -1, 2, byteArray6, 52, (int) (byte) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.longToByteArray((long) (byte) 0, 0, byteArray19, 0, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 1, 0, byteArray22, (int) (byte) 0, (int) (byte) 10);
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
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
    }

    @Test
    public void test00938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00938");
        java.util.UUID uUID0 = null;
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) 0 };
        int int16 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray11, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray11, 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray19, (int) '2', 0);
        byte[] byteArray25 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray19, (int) 'a', (int) (byte) 0);
        byte[] byteArray28 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) (byte) 1, byteArray25, 13, (int) (short) -1);
        int int33 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray25, 0, (int) ' ', 97, 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray36 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray25, (int) '1', 4);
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
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 32 + "'", int33 == 32);
    }

    @Test
    public void test00939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00939");
        int int1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToInt('5');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 10 + "'", int1 == 10);
    }

    @Test
    public void test00940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00940");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) 1, 48, "hi!", 52, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00941");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("", (int) '2', (short) (byte) 0, (int) 'b', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00942");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) (byte) 10, (-1), "hi!", 97, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00943");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        long long28 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray23, (int) (byte) 0, (long) 11, (int) (short) -1, 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) (short) -1, 13, shortArray23, 11, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 11 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 10L + "'", long20 == 10L);
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) 100, (short) 10, (short) -1, (short) -1, (short) -1, (short) 10 });
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 11L + "'", long28 == 11L);
    }

    @Test
    public void test00944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00944");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        int int16 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray6, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        long long22 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) '0', (long) 'a', (int) (byte) 100, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char24 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6, (int) '1');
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
    }

    @Test
    public void test00945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00945");
        short[] shortArray12 = new short[] { (short) 100, (short) 10, (short) -1, (byte) -1, (byte) -1, (short) 10 };
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) 1, 1, shortArray12, (int) ' ', (int) (byte) 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray12, (int) (byte) 100, 10L, (int) (byte) 100, 0);
        short[] shortArray23 = org.apache.commons.lang3.Conversion.longToShortArray((long) (byte) 100, (int) (short) 0, shortArray12, (int) (short) 1, (int) (short) -1);
        int int28 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray12, (int) 'd', (int) (short) 1, (int) 'd', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.Conversion.intToShortArray((int) ' ', (int) (short) 1, shortArray12, (-1), (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nShorts - 1) * 16 + srcPos >= 32");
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
    }

    @Test
    public void test00946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00946");
        boolean[] booleanArray6 = new boolean[] { false, true, false, false, false, false };
        byte byte11 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray6, 1, (byte) 1, 5, 0);
        char char13 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray6, 5);
        long long18 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) (byte) 100, (long) (short) 100, 0, (-1));
        // The following exception was thrown during execution in test generation
        try {
            long long23 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray6, (int) (byte) 1, (long) (short) 100, 11, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, false, false, false });
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '0' + "'", char13 == '0');
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 100L + "'", long18 == 100L);
    }

    @Test
    public void test00947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00947");
        int[] intArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray0, (int) ' ', (long) 5, 5, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00948");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", 4, (byte) 10, 10, 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 10 + "'", byte5 == (byte) 10);
    }

    @Test
    public void test00949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00949");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('1');
        long long6 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray1, 32, (long) 35, 32, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: 10487362 is not within array length 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, false, false, false });
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
    }

    @Test
    public void test00950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00950");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("hi!", 13, (long) 1, (int) (byte) 10, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00951");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("h5000000000", 97, (byte) 10, (int) '0', 48);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00952");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        char char20 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray23 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray8, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=6, srcPos=8");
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
    public void test00953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00953");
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
            byte[] byteArray41 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID0, byteArray28, 48, 11);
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
    public void test00954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00954");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(48, (int) '5', "", (int) (short) 0, 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00955");
        boolean[] booleanArray8 = new boolean[] { false, true, false, false, false, false };
        byte byte13 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, 1, (byte) 1, 5, 0);
        int int18 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray8, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char19 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        boolean[] booleanArray22 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray8, (int) '1', 0);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray8);
        char char24 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray8);
        char char25 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray8);
        // The following exception was thrown during execution in test generation
        try {
            byte byte30 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray8, (int) (byte) 0, (byte) 0, (int) '#', (int) 'd');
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
    }

    @Test
    public void test00956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00956");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("h5000000000", (int) 'b', (short) (byte) 100, (int) '0', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00957");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 100, 0, "h5000000000", 48, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00958");
        boolean[] booleanArray12 = new boolean[] { false, true, false, false, false, false };
        byte byte17 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray12, 1, (byte) 1, 5, 0);
        int int22 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray12, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char23 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray12);
        boolean[] booleanArray26 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray12, (int) '1', 0);
        boolean[] booleanArray29 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray12, 52, (int) (byte) -1);
        boolean[] booleanArray32 = org.apache.commons.lang3.Conversion.shortToBinary((short) -1, (int) (byte) 10, booleanArray29, (int) (short) 100, 0);
        char char33 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray32);
        long long38 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray32, (int) (byte) 1, (long) '2', (int) (byte) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long43 = org.apache.commons.lang3.Conversion.binaryToLong(booleanArray32, 13, (long) 52, (-1), (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 13 out of bounds for length 6");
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
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '2' + "'", char33 == '2');
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 50L + "'", long38 == 50L);
    }

    @Test
    public void test00959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00959");
        int[] intArray7 = new int[] { '5' };
        int[] intArray10 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray7, (-1), (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray7, (int) (short) 1, 0);
        int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray((long) '8', (int) '4', intArray13, (int) (byte) 10, 0);
        // The following exception was thrown during execution in test generation
        try {
            long long21 = org.apache.commons.lang3.Conversion.intArrayToLong(intArray13, 35, 4L, (int) 'd', 5);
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
    public void test00960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00960");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        byte[] byteArray10 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, (int) 'b', byteArray7, (-1), (int) (byte) 0);
        long long15 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray10, 98, (long) '2', 0, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray10, 97, (int) (short) 100, (int) (short) -1, 100);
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
    }

    @Test
    public void test00961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00961");
        short[] shortArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray0, (int) (byte) 100, (long) 0, (int) (byte) 100, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"src\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00962");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 100, (int) '2', "hi!", 5, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00963");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray12, (int) (short) 100, 0);
        long long20 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray15, 0, (long) (short) 1, 0, 1);
        // The following exception was thrown during execution in test generation
        try {
            long long25 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray15, (int) (short) -1, (long) 13, (-1), (int) (byte) 100);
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
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + 1L + "'", long20 == 1L);
    }

    @Test
    public void test00964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00964");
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
            char char37 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray29, (int) '2');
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
        org.junit.Assert.assertTrue("'" + char34 + "' != '" + '0' + "'", char34 == '0');
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '2' + "'", char35 == '2');
    }

    @Test
    public void test00965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00965");
        // The following exception was thrown during execution in test generation
        try {
            short short5 = org.apache.commons.lang3.Conversion.hexToShort("hi!", (int) 'd', (short) 0, 1, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 100 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00966");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.longToHex((long) 8, 48, "hi!", (int) (byte) -1, (int) '8');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00967");
        byte[] byteArray12 = new byte[] { (byte) 10, (byte) 0 };
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray12, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray12, 0, (int) (short) 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', (int) '1', byteArray20, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.shortToByteArray((short) 100, 52, byteArray20, (int) 'a', (int) (byte) 0);
        byte[] byteArray29 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 97, byteArray26, (int) ' ', 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray32 = org.apache.commons.lang3.Conversion.longToByteArray((long) '2', (int) 'd', byteArray26, 35, 35);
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
    public void test00968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00968");
        short[] shortArray4 = new short[] {};
        int int9 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray4, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray12 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray4, (int) (short) 1, (int) (byte) 0);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray((-1), (int) (short) 1, shortArray12, (int) (short) 100, 0);
        int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) (short) 0, (int) 'a', 35, (int) '8');
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) (byte) -1, (int) (short) 100, 100, 4);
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
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 97 + "'", int20 == 97);
    }

    @Test
    public void test00969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00969");
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray7 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray4, (int) (short) -1, (int) (byte) 0);
        short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, 0, (short) 10, (int) '4', (int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.Conversion.intToByteArray(35, 35, byteArray7, 13, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 10 + "'", short12 == (short) 10);
    }

    @Test
    public void test00970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00970");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex(0, 98, "", 8, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00971");
        byte[] byteArray0 = new byte[] {};
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray0, 2, (long) 10, 0, 98);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
    }

    @Test
    public void test00972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00972");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary('2');
        byte byte6 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray1, 8, (byte) 10, (-1), (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 48 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { false, false, true, false });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 10 + "'", byte6 == (byte) 10);
    }

    @Test
    public void test00973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00973");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.intToHex((int) '8', (int) '5', "hi!", 11, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00974");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray14, 4, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray(11, 1, shortArray22, 10, 5);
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
    public void test00975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00975");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("", (int) 'd', (long) '4', (int) (short) 10, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 64");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00976");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            int int9 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray1, (int) (byte) -1, 10487362, (int) (short) 100, 13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'd' + "'", char2 == 'd');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + 'b' + "'", char3 == 'b');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'd' + "'", char4 == 'd');
    }

    @Test
    public void test00977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00977");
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
            short short40 = org.apache.commons.lang3.Conversion.binaryToShort(booleanArray10, 2, (short) 0, 11, 5);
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
    public void test00978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00978");
        // The following exception was thrown during execution in test generation
        try {
            int int5 = org.apache.commons.lang3.Conversion.hexToInt("hi!", 0, 10487362, (int) (short) 10, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + dstPos >= 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00979");
        boolean[] booleanArray1 = org.apache.commons.lang3.Conversion.hexDigitToBinary('b');
        char char2 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        char char3 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1);
        char char4 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray1);
        // The following exception was thrown during execution in test generation
        try {
            char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray1, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 97 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] { true, true, false, true });
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'd' + "'", char2 == 'd');
        org.junit.Assert.assertTrue("'" + char3 + "' != '" + 'b' + "'", char3 == 'b');
        org.junit.Assert.assertTrue("'" + char4 + "' != '" + 'd' + "'", char4 == 'd');
    }

    @Test
    public void test00980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00980");
        boolean[] booleanArray5 = org.apache.commons.lang3.Conversion.hexDigitToBinary('2');
        char char6 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray5);
        boolean[] booleanArray9 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, 2, booleanArray5, (-1), (int) (short) 0);
        byte byte14 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray9, 11, (byte) 10, 5, 0);
        char char16 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray9, 0);
        char char17 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray9);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray20 = org.apache.commons.lang3.Conversion.longToBinary((long) 2, (int) 'a', booleanArray9, (int) ' ', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools -  1 + srcPos >= 64");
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
    }

    @Test
    public void test00981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00981");
        boolean[] booleanArray3 = org.apache.commons.lang3.Conversion.hexDigitToBinary('5');
        boolean[] booleanArray6 = org.apache.commons.lang3.Conversion.shortToBinary((short) (byte) 0, 2, booleanArray3, 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray3, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: src.length - srcPos < 4: src.length=4, srcPos=4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true, false });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, false, true, false });
    }

    @Test
    public void test00982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00982");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 100, (int) '5', "", 0, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00983");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray24 = org.apache.commons.lang3.Conversion.intToBinary((int) (byte) 100, (int) 'a', booleanArray10, (int) '1', 0);
        boolean[] booleanArray27 = org.apache.commons.lang3.Conversion.longToBinary((long) (byte) 0, 0, booleanArray10, 52, (int) (byte) -1);
        char char28 = org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(booleanArray10);
        // The following exception was thrown during execution in test generation
        try {
            int int33 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, 53, 0, 48, 10);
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
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '0' + "'", char28 == '0');
    }

    @Test
    public void test00984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00984");
        boolean[] booleanArray10 = new boolean[] { false, true, false, false, false, false };
        byte byte15 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray10, 1, (byte) 1, 5, 0);
        int int20 = org.apache.commons.lang3.Conversion.binaryToInt(booleanArray10, (int) ' ', (int) '4', (int) (byte) 0, (int) (byte) -1);
        char char21 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray10);
        char char22 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray10);
        boolean[] booleanArray25 = org.apache.commons.lang3.Conversion.intToBinary(10, 11, booleanArray10, 10, (int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray28 = org.apache.commons.lang3.Conversion.byteToBinary((byte) 0, (int) '0', booleanArray25, 2, 1);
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
    public void test00985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00985");
        short[] shortArray6 = new short[] {};
        int int11 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray6, 100, (int) (byte) 100, (int) (byte) 1, (int) (byte) -1);
        short[] shortArray14 = org.apache.commons.lang3.Conversion.intToShortArray((int) (byte) -1, 2, shortArray6, (int) (short) 1, (int) (byte) 0);
        int int19 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray14, (int) '0', (int) 'd', 100, (int) (short) 0);
        short[] shortArray22 = org.apache.commons.lang3.Conversion.intToShortArray((int) '2', 0, shortArray14, 4, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray25 = org.apache.commons.lang3.Conversion.intToShortArray(48, (int) '1', shortArray22, 8, 97);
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
    public void test00986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00986");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.Conversion.shortToHex((short) (byte) 1, (int) 'a', "hi!", (int) (short) 0, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHexs - 1) * 4 + srcPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00987");
        java.util.UUID uUID4 = null;
        byte[] byteArray7 = new byte[] { (byte) 10, (byte) 0 };
        int int12 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        int int17 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray7, (int) (short) 1, (int) (byte) -1, (int) ' ', (int) (byte) -1);
        byte[] byteArray20 = org.apache.commons.lang3.Conversion.uuidToByteArray(uUID4, byteArray7, (int) '1', 0);
        byte[] byteArray23 = org.apache.commons.lang3.Conversion.intToByteArray((int) '2', 0, byteArray7, (int) '2', 0);
        byte[] byteArray26 = org.apache.commons.lang3.Conversion.intToByteArray(52, (-1), byteArray7, 0, 2);
        // The following exception was thrown during execution in test generation
        try {
            short short31 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray7, (int) '6', (short) 100, 98, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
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
    public void test00988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00988");
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 0 };
        int int13 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray8, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        byte[] byteArray16 = org.apache.commons.lang3.Conversion.longToByteArray(0L, (int) 'b', byteArray8, 0, (int) (short) 0);
        byte[] byteArray19 = org.apache.commons.lang3.Conversion.intToByteArray(10, (int) '#', byteArray8, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray22 = org.apache.commons.lang3.Conversion.intToByteArray((int) 'a', 32, byteArray8, (int) (byte) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int27 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray22, 5, 32, (int) '1', 1);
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
    }

    @Test
    public void test00989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00989");
        // The following exception was thrown during execution in test generation
        try {
            long long5 = org.apache.commons.lang3.Conversion.hexToLong("hi!", (int) 'a', 11L, 13, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 97 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00990");
        int[] intArray7 = new int[] { '5' };
        int[] intArray10 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray7, (-1), (-1));
        int[] intArray13 = org.apache.commons.lang3.Conversion.longToIntArray((long) 'a', 0, intArray7, (int) (short) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray16 = org.apache.commons.lang3.Conversion.longToIntArray((long) (-1), 10487362, intArray7, (int) (short) 0, 8);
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
    }

    @Test
    public void test00991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00991");
        byte[] byteArray2 = new byte[] { (byte) 10, (byte) 0 };
        int int7 = org.apache.commons.lang3.Conversion.byteArrayToInt(byteArray2, (int) (byte) 10, (int) (short) -1, (int) 'a', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            short short12 = org.apache.commons.lang3.Conversion.byteArrayToShort(byteArray2, (int) (short) -1, (short) (byte) -1, 100, 10487362);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nBytes - 1) * 8 + dstPos >= 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
    }

    @Test
    public void test00992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00992");
        java.lang.String str5 = org.apache.commons.lang3.Conversion.byteToHex((byte) 1, 5, "h5000000000", (int) '6', (int) (byte) -1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "h5000000000" + "'", str5, "h5000000000");
    }

    @Test
    public void test00993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00993");
        boolean[] booleanArray6 = new boolean[] { true, false, true, true };
        char char7 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray6);
        char char8 = org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(booleanArray6);
        boolean[] booleanArray11 = org.apache.commons.lang3.Conversion.shortToBinary((short) 10, 13, booleanArray6, 8, (int) (byte) 0);
        byte byte16 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray11, (int) 'a', (byte) 10, (-1), 0);
        // The following exception was thrown during execution in test generation
        try {
            char char18 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray11, (int) (short) 10);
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
        org.junit.Assert.assertTrue("'" + byte16 + "' != '" + (byte) 10 + "'", byte16 == (byte) 10);
    }

    @Test
    public void test00994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00994");
        short[] shortArray7 = new short[] { (short) -1, (byte) 100, (byte) 100, (short) 1, (byte) 10 };
        long long12 = org.apache.commons.lang3.Conversion.shortArrayToLong(shortArray7, 52, (long) (short) 1, 11, (int) (short) -1);
        short[] shortArray15 = org.apache.commons.lang3.Conversion.intToShortArray(100, 4, shortArray7, (int) 'd', (int) (short) 0);
        int int20 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) '5', (int) '0', 10487362, 0);
        // The following exception was thrown during execution in test generation
        try {
            int int25 = org.apache.commons.lang3.Conversion.shortArrayToInt(shortArray15, (int) '1', (int) 'a', (int) '4', 53);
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
    public void test00995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00995");
        int[] intArray5 = new int[] { '5' };
        int[] intArray8 = org.apache.commons.lang3.Conversion.longToIntArray((-1L), (int) '4', intArray5, (-1), (-1));
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray11 = org.apache.commons.lang3.Conversion.longToIntArray((long) 35, (-1), intArray8, (int) 'b', 13);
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
    public void test00996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00996");
        boolean[] booleanArray4 = new boolean[] { true, false, true, true };
        char char5 = org.apache.commons.lang3.Conversion.binaryToHexDigit(booleanArray4);
        // The following exception was thrown during execution in test generation
        try {
            byte byte10 = org.apache.commons.lang3.Conversion.binaryToByte(booleanArray4, 10, (byte) -1, (int) '4', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: nBools - 1 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] { true, false, true, true });
        org.junit.Assert.assertTrue("'" + char5 + "' != '" + 'd' + "'", char5 == 'd');
    }

    @Test
    public void test00997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00997");
        // The following exception was thrown during execution in test generation
        try {
            byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", 0, (byte) 0, 35, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: (nHex - 1) * 4 + dstPos >= 8");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00998");
        byte byte5 = org.apache.commons.lang3.Conversion.hexToByte("hi!", 32, (byte) 10, 2, 0);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 10 + "'", byte5 == (byte) 10);
    }

    @Test
    public void test00999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test00999");
        byte[] byteArray2 = new byte[] {};
        byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray2, (int) (short) -1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            long long10 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, (int) '1', (long) '8', 0, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 49 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
    }

    @Test
    public void test01000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ConversionRandoopTest1.test01000");
        byte[] byteArray2 = new byte[] {};
        byte[] byteArray5 = org.apache.commons.lang3.Conversion.shortToByteArray((short) (byte) 100, (int) '8', byteArray2, (int) (short) -1, (int) (byte) 0);
        long long10 = org.apache.commons.lang3.Conversion.byteArrayToLong(byteArray5, (int) 'a', (long) (short) 100, (int) (byte) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.util.UUID uUID12 = org.apache.commons.lang3.Conversion.byteArrayToUuid(byteArray5, (int) '2');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Need at least 16 bytes for UUID");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 100L + "'", long10 == 100L);
    }
}

