package org.apache.commons.lang3.math;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class NumberUtilsRandoopTest1 {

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
    public void test0501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0501");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) ' ', (-99));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0502");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 10, (short) (byte) 10, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test0503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0503");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) 35L);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 35.0d + "'", double2 == 35.0d);
    }

    @Test
    public void test0504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0504");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("hi!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
    }

    @Test
    public void test0505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0505");
        double[] doubleArray2 = new double[] { 10L, 100.0f };
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        java.lang.Class<?> wildcardClass6 = doubleArray2.getClass();
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] { 10.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 10.0d + "'", double4 == 10.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 100.0d + "'", double5 == 100.0d);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0506");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 10, (byte) -1, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test0507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0507");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-100.0d), (int) (byte) 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0508");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-9), (float) 1, (float) 0);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test0509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0509");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(10.0f, 10.0f, (float) (-2147483648L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test0510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0510");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 100, (byte) 10, (byte) -1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test0511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0511");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(2, (int) (byte) 1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0512");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (short) 0, (long) (byte) -1, (long) 90);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 90L + "'", long3 == 90L);
    }

    @Test
    public void test0513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0513");
        long[] longArray4 = new long[] { (short) 1, (byte) 10, (byte) -1, (byte) 10 };
        long long5 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long6 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long7 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        long long10 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, (-1L), 10L });
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10L + "'", long7 == 10L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10L + "'", long9 == 10L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
    }

    @Test
    public void test0514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0514");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 100, (short) 0, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0515");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((byte) 10, (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0516");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
    }

    @Test
    public void test0517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0517");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) 10);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 10.0d + "'", double2 == 10.0d);
    }

    @Test
    public void test0518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0518");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-1.0f));
        org.junit.Assert.assertNotNull(bigDecimal1);
    }

    @Test
    public void test0519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0519");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) 10, (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test0520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0520");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(10, 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0521");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(10L, 90L, (-99L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-99L) + "'", long3 == (-99L));
    }

    @Test
    public void test0522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0522");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 10, (short) (byte) -1, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test0523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0523");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) 0, (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-100) + "'", int2 == (-100));
    }

    @Test
    public void test0524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0524");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("", (int) '#', roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: A blank string is not a valid number");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0525");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-2147483648L), (float) 2, (float) (byte) 0);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-2.1474836E9f) + "'", float3 == (-2.1474836E9f));
    }

    @Test
    public void test0526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0526");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(0.0f, 2.1474836E9f, (float) (-1L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.1474836E9f + "'", float3 == 2.1474836E9f);
    }

    @Test
    public void test0527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0527");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 100, (byte) 0, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0528");
        float[] floatArray3 = new float[] { 10L, 100, (short) -1 };
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float5 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float6 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 10.0f, 100.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + (-1.0f) + "'", float4 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float5 + "' != '" + 100.0f + "'", float5 == 100.0f);
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + (-1.0f) + "'", float6 == (-1.0f));
    }

    @Test
    public void test0529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0529");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (short) 10, (long) (short) 1, (long) 97);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
    }

    @Test
    public void test0530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0530");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 90, 0L, 0L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 90L + "'", long3 == 90L);
    }

    @Test
    public void test0531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0531");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (short) -1, (long) 10, (long) 10);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
    }

    @Test
    public void test0532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0532");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", 2);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 2 + "'", int2 == 2);
    }

    @Test
    public void test0533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0533");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(90L, (long) 101, (-1L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 101L + "'", long3 == 101L);
    }

    @Test
    public void test0534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0534");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-101.0f), (-101), roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (byte) 1);
        java.math.RoundingMode roundingMode7 = null;
        java.math.BigDecimal bigDecimal8 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 32, roundingMode7);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal8);
    }

    @Test
    public void test0535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0535");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 0, (short) (byte) 100, (short) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0536");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(101, (int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 101 + "'", int3 == 101);
    }

    @Test
    public void test0537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0537");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (byte) 1, (-100));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0538");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) 100, (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
    }

    @Test
    public void test0539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0539");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (short) -1, 101, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 101 + "'", int3 == 101);
    }

    @Test
    public void test0540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0540");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, (int) 'a', roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal0, (double) (short) 0);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
    }

    @Test
    public void test0541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0541");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) -1, (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-11) + "'", int2 == (-11));
    }

    @Test
    public void test0542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0542");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 1, (byte) 100, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test0543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0543");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 2, (double) 35L, (-1.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-1.0d) + "'", double3 == (-1.0d));
    }

    @Test
    public void test0544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0544");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(10, (-99), 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-99) + "'", int3 == (-99));
    }

    @Test
    public void test0545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0545");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-99), (int) (short) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-99) + "'", int3 == (-99));
    }

    @Test
    public void test0546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0546");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) 97);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 97.0f + "'", float2 == 97.0f);
    }

    @Test
    public void test0547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0547");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-10), 90.0d, (double) 100L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-10.0d) + "'", double3 == (-10.0d));
    }

    @Test
    public void test0548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0548");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) 101L);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 101.0f + "'", float2 == 101.0f);
    }

    @Test
    public void test0549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0549");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) 10, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-90) + "'", int2 == (-90));
    }

    @Test
    public void test0550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0550");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) '#', (long) (-100), (long) (short) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-100L) + "'", long3 == (-100L));
    }

    @Test
    public void test0551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0551");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 10, (short) -1, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test0552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0552");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 1, (byte) -1, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test0553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0553");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 1, (byte) 100, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0554");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.147483647E9d, (-11), roundingMode2);
        java.lang.Class<?> wildcardClass4 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0555");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d);
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, (int) (short) 10, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test0556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0556");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(10L, (long) 90);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0557");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 0, (byte) 1, (byte) -1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 1 + "'", byte3 == (byte) 1);
    }

    @Test
    public void test0558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0558");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-10L), (long) ' ', 90L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 90L + "'", long3 == 90L);
    }

    @Test
    public void test0559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0559");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 1, (byte) 1, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
    }

    @Test
    public void test0560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0560");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(99, 99, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 99 + "'", int3 == 99);
    }

    @Test
    public void test0561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0561");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("", 97, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: A blank string is not a valid number");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0562");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) '#', (float) (-2147483648L), (float) (-11));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-2.1474836E9f) + "'", float3 == (-2.1474836E9f));
    }

    @Test
    public void test0563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0563");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-10), (long) (-9), (long) 99);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-10L) + "'", long3 == (-10L));
    }

    @Test
    public void test0564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0564");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-11), 90);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0565");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-100.0d), (int) (short) 100, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 0, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test0566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0566");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 100, (short) (byte) 1, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0567");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) 10, (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0568");
        short[] shortArray2 = new short[] { (byte) -1, (byte) 0 };
        short short3 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short4 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short5 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short6 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] { (short) -1, (short) 0 });
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
        org.junit.Assert.assertTrue("'" + short4 + "' != '" + (short) 0 + "'", short4 == (short) 0);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 0 + "'", short5 == (short) 0);
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
    }

    @Test
    public void test0569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0569");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-100L), (long) 101, (long) (-10));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 101L + "'", long3 == 101L);
    }

    @Test
    public void test0570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0570");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 0, (float) (byte) 1, (float) (-1L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test0571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0571");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 1, (-11.0f), (float) 'a');
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-11.0f) + "'", float3 == (-11.0f));
    }

    @Test
    public void test0572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0572");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", (int) (byte) 10, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0573");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 2, (long) 0, 0L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
    }

    @Test
    public void test0574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0574");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 10, 100, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0575");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(0, (-11), (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-11) + "'", int3 == (-11));
    }

    @Test
    public void test0576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0576");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) (short) -1);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-1.0d) + "'", double2 == (-1.0d));
    }

    @Test
    public void test0577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0577");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(97, 0, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0578");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max(32.0d, (double) (short) 10, (double) 10L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 32.0d + "'", double3 == 32.0d);
    }

    @Test
    public void test0579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0579");
        byte[] byteArray4 = new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        byte byte5 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 1 + "'", byte5 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 1 + "'", byte6 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 1 + "'", byte7 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 1 + "'", byte8 == (byte) 1);
    }

    @Test
    public void test0580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0580");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 100, (byte) 100, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
    }

    @Test
    public void test0581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0581");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 0, (byte) 1, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0582");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 2, (long) '#', (long) 99);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 99L + "'", long3 == 99L);
    }

    @Test
    public void test0583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0583");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 32 + "'", int7 == 32);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
    }

    @Test
    public void test0584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0584");
        short[] shortArray2 = new short[] { (byte) -1, (byte) 0 };
        short short3 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short4 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short5 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short6 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short7 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] { (short) -1, (short) 0 });
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
        org.junit.Assert.assertTrue("'" + short4 + "' != '" + (short) -1 + "'", short4 == (short) -1);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) 0 + "'", short7 == (short) 0);
    }

    @Test
    public void test0585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0585");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) (byte) 1);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 1.0f + "'", float2 == 1.0f);
    }

    @Test
    public void test0586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0586");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-100L), (long) (-11));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0587");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", 0.0d);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test0588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0588");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) -1, (short) 100, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0589");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (-11.0f));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-11.0f) + "'", float2 == (-11.0f));
    }

    @Test
    public void test0590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0590");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", 2L);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 2L + "'", long2 == 2L);
    }

    @Test
    public void test0591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0591");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, 2, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 'a');
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
    }

    @Test
    public void test0592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0592");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 90, 32.0d, (double) '4');
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 90.0d + "'", double3 == 90.0d);
    }

    @Test
    public void test0593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0593");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 2147483647L, (double) 0L, (double) 101.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483647E9d + "'", double3 == 2.147483647E9d);
    }

    @Test
    public void test0594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0594");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 1, (short) 0, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test0595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0595");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(0.0f, 0.0f, (float) 32);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 32.0f + "'", float3 == 32.0f);
    }

    @Test
    public void test0596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0596");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) 10, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test0597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0597");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, (int) ' ', roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test0598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0598");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.147483648E9d);
        java.math.RoundingMode roundingMode3 = null;
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, (-99), roundingMode3);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal4);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 2.147483648E9d + "'", double5 == 2.147483648E9d);
    }

    @Test
    public void test0599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0599");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 52, (long) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0600");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-101), (int) ' ', (-90));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-101) + "'", int3 == (-101));
    }

    @Test
    public void test0601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0601");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-90), (double) (-9), (-101.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test0602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0602");
        short short2 = org.apache.commons.lang3.math.NumberUtils.toShort("", (short) -1);
        org.junit.Assert.assertTrue("'" + short2 + "' != '" + (short) -1 + "'", short2 == (short) -1);
    }

    @Test
    public void test0603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0603");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.147483648E9d, 10, roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test0604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0604");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((byte) -1, (byte) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0605");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 10.0f, (int) '4', roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (int) (short) 1, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test0606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0606");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-9.0d));
        org.junit.Assert.assertNotNull(bigDecimal1);
    }

    @Test
    public void test0607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0607");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(90.0f, (float) 2147483647L, (float) (byte) 1);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test0608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0608");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-10L), 0L, (long) 10);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
    }

    @Test
    public void test0609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0609");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.RoundingMode roundingMode4 = null;
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal2, (int) (short) -1, roundingMode4);
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal2);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertNotNull(bigDecimal5);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 1.0d + "'", double6 == 1.0d);
    }

    @Test
    public void test0610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0610");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (short) 1, (long) 101, (long) 52);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test0611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0611");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, 100, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0612");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 90.0f);
        org.junit.Assert.assertNotNull(bigDecimal1);
    }

    @Test
    public void test0613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0613");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(2147483647L, (long) (-10), (long) 'a');
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-10L) + "'", long3 == (-10L));
    }

    @Test
    public void test0614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0614");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) ' ', (-1), (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0615");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0616");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(2147483647L, (long) 1, (-9L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 2147483647L + "'", long3 == 2147483647L);
    }

    @Test
    public void test0617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0617");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 10, (byte) 1, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0618");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-2.1474836E9f), (double) 32, (double) 10);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-2.147483648E9d) + "'", double3 == (-2.147483648E9d));
    }

    @Test
    public void test0619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0619");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-1), (-100L), (long) 90);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-100L) + "'", long3 == (-100L));
    }

    @Test
    public void test0620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0620");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (-101.0f));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-101.0f) + "'", float2 == (-101.0f));
    }

    @Test
    public void test0621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0621");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", (-100), roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0622");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 10, (float) 10L, (float) 1);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test0623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0623");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 2147483647L, (double) 0L, (double) 99);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483647E9d + "'", double3 == 2.147483647E9d);
    }

    @Test
    public void test0624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0624");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 32, (float) 99, (float) (-9L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-9.0f) + "'", float3 == (-9.0f));
    }

    @Test
    public void test0625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0625");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (short) 100, (double) 52, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 100.0d + "'", double3 == 100.0d);
    }

    @Test
    public void test0626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0626");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f, (int) ' ', roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, 0.0d);
        java.math.RoundingMode roundingMode7 = null;
        java.math.BigDecimal bigDecimal8 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 2, roundingMode7);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 1.0d + "'", double5 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal8);
    }

    @Test
    public void test0627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0627");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 97.0f, (double) 100, (double) (-9L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test0628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0628");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("hi!", 2);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 2 + "'", int2 == 2);
    }

    @Test
    public void test0629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0629");
        int[] intArray0 = new int[] {};
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.math.NumberUtils.max(intArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Array cannot be empty.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray0);
        org.junit.Assert.assertArrayEquals(intArray0, new int[] {});
    }

    @Test
    public void test0630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0630");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 90L, 32.0f, (float) 101);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 101.0f + "'", float3 == 101.0f);
    }

    @Test
    public void test0631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0631");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 10, (short) (byte) -1, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0632");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 10.0d);
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 10.0d + "'", double2 == 10.0d);
    }

    @Test
    public void test0633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0633");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 0, (byte) 1, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0634");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) '4', (long) 1, (-100L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-100L) + "'", long3 == (-100L));
    }

    @Test
    public void test0635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0635");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 10, (short) (byte) 0, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test0636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0636");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 10, (byte) 10, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
    }

    @Test
    public void test0637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0637");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(100L, (long) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0638");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) (short) 10);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 10.0f + "'", float2 == 10.0f);
    }

    @Test
    public void test0639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0639");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", (-100));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-100) + "'", int2 == (-100));
    }

    @Test
    public void test0640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0640");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", (long) 101);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 101L + "'", long2 == 101L);
    }

    @Test
    public void test0641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0641");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(97, 97, (-100));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-100) + "'", int3 == (-100));
    }

    @Test
    public void test0642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0642");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 100, (byte) 0, (byte) -1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test0643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0643");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 1, (byte) 0, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test0644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0644");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("", (-90), roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: A blank string is not a valid number");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0645");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) -1, (byte) 100, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test0646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0646");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((-2.1474836E9f), (float) 32L, (float) 99);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-2.1474836E9f) + "'", float3 == (-2.1474836E9f));
    }

    @Test
    public void test0647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0647");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 1, (-9), (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test0648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0648");
        short[] shortArray0 = new short[] {};
        // The following exception was thrown during execution in test generation
        try {
            short short1 = org.apache.commons.lang3.math.NumberUtils.min(shortArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Array cannot be empty.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
    }

    @Test
    public void test0649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0649");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 10, (short) 100, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test0650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0650");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 0, (long) (byte) 1, (long) 0);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test0651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0651");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, (int) (short) 1, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        java.lang.Class<?> wildcardClass6 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0652");
        float[] floatArray3 = new float[] { 10L, 100, (short) -1 };
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float5 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float6 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float7 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float8 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 10.0f, 100.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + (-1.0f) + "'", float4 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float5 + "' != '" + (-1.0f) + "'", float5 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + 100.0f + "'", float6 == 100.0f);
        org.junit.Assert.assertTrue("'" + float7 + "' != '" + 100.0f + "'", float7 == 100.0f);
        org.junit.Assert.assertTrue("'" + float8 + "' != '" + 100.0f + "'", float8 == 100.0f);
    }

    @Test
    public void test0653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0653");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(2, (-1), (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test0654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0654");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (short) 100, (float) 1L, (float) 'a');
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test0655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0655");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) -1, (short) -1, (short) (byte) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test0656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0656");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 10, (short) 0, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0657");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("hi!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0658");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(90, (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0659");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-10.0d), (int) ' ', roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0660");
        short short2 = org.apache.commons.lang3.math.NumberUtils.toShort("", (short) (byte) 10);
        org.junit.Assert.assertTrue("'" + short2 + "' != '" + (short) 10 + "'", short2 == (short) 10);
    }

    @Test
    public void test0661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0661");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 10, (double) (-99), (double) (-100));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
    }

    @Test
    public void test0662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0662");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", 90L);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 90L + "'", long2 == 90L);
    }

    @Test
    public void test0663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0663");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 1, (byte) 10, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0664");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 52.0d, (int) (short) -1, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0665");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) -1, (int) (short) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test0666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0666");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-99), (float) (short) 100, 10.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test0667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0667");
        long[] longArray0 = new long[] {};
        // The following exception was thrown during execution in test generation
        try {
            long long1 = org.apache.commons.lang3.math.NumberUtils.max(longArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Array cannot be empty.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray0);
        org.junit.Assert.assertArrayEquals(longArray0, new long[] {});
    }

    @Test
    public void test0668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0668");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 100, (byte) 1, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test0669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0669");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 52.0f, 2, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 52.0d + "'", double4 == 52.0d);
    }

    @Test
    public void test0670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0670");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 10, 2.1474836E9f, (float) (byte) 1);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test0671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0671");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 100, (short) (byte) 100, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0672");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-11.0d), 99, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0673");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 90L, (float) (-10), 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 90.0f + "'", float3 == 90.0f);
    }

    @Test
    public void test0674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0674");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max(100.0d, (double) (byte) 100, (double) 32);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 100.0d + "'", double3 == 100.0d);
    }

    @Test
    public void test0675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0675");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 0, (short) 0, (short) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test0676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0676");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) 100, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test0677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0677");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) (-11));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-11.0f) + "'", float2 == (-11.0f));
    }

    @Test
    public void test0678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0678");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(90, 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0679");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) -1, (short) 0, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test0680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0680");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-9.0f));
        org.junit.Assert.assertNotNull(bigDecimal1);
    }

    @Test
    public void test0681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0681");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) (short) 100);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 100.0d + "'", double2 == 100.0d);
    }

    @Test
    public void test0682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0682");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test0683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0683");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (short) -1, 32.0f, (float) ' ');
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 32.0f + "'", float3 == 32.0f);
    }

    @Test
    public void test0684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0684");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 52.0f, (double) 10.0f, (-9.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test0685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0685");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (short) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0686");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 1, (byte) -1, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 1 + "'", byte3 == (byte) 1);
    }

    @Test
    public void test0687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0687");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, (-101), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0688");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(0, 0, (-9));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-9) + "'", int3 == (-9));
    }

    @Test
    public void test0689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0689");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 'a', (long) 1, (long) 97);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test0690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0690");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 1, (byte) 0, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0691");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("hi!", (-10));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-10) + "'", int2 == (-10));
    }

    @Test
    public void test0692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0692");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("", (-100), roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: A blank string is not a valid number");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0693");
        short short2 = org.apache.commons.lang3.math.NumberUtils.toShort("hi!", (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short2 + "' != '" + (short) 0 + "'", short2 == (short) 0);
    }

    @Test
    public void test0694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0694");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) 2.1474836E9f);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 2.147483648E9d + "'", double2 == 2.147483648E9d);
    }

    @Test
    public void test0695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0695");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 1, (short) 10, (short) (byte) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test0696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0696");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) 2147483647L);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 2.1474836E9f + "'", float2 == 2.1474836E9f);
    }

    @Test
    public void test0697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0697");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 10, (byte) -1, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
    }

    @Test
    public void test0698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0698");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(97L, (-99L), (-9L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
    }

    @Test
    public void test0699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0699");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 32.0d, 0, roundingMode2);
        java.lang.Class<?> wildcardClass4 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0700");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 10, (short) (byte) 0, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test0701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0701");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(52.0f, 0.0f, (float) 101L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 101.0f + "'", float3 == 101.0f);
    }

    @Test
    public void test0702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0702");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d);
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        java.lang.Class<?> wildcardClass5 = bigDecimal1.getClass();
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 97.0d + "'", double4 == 97.0d);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0703");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 2, (float) (byte) 1, (float) ' ');
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test0704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0704");
        float[] floatArray1 = new float[] { ' ' };
        float float2 = org.apache.commons.lang3.math.NumberUtils.max(floatArray1);
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(floatArray1);
        org.junit.Assert.assertNotNull(floatArray1);
        org.junit.Assert.assertArrayEquals(floatArray1, new float[] { 32.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 32.0f + "'", float2 == 32.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 32.0f + "'", float3 == 32.0f);
    }

    @Test
    public void test0705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0705");
        short[] shortArray5 = new short[] { (short) 10, (short) 0, (byte) 0, (byte) 1, (short) 0 };
        short short6 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short7 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short8 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short9 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short10 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short11 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short12 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short13 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) 10, (short) 0, (short) 0, (short) 1, (short) 0 });
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) 0 + "'", short6 == (short) 0);
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) 0 + "'", short7 == (short) 0);
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) 10 + "'", short8 == (short) 10);
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) 10 + "'", short9 == (short) 10);
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) 0 + "'", short10 == (short) 0);
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) 0 + "'", short11 == (short) 0);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 0 + "'", short12 == (short) 0);
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) 0 + "'", short13 == (short) 0);
    }

    @Test
    public void test0706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0706");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 10, 0.0f, (float) (-1));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test0707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0707");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (short) 100, (float) 2, (float) 32);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.0f + "'", float3 == 2.0f);
    }

    @Test
    public void test0708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0708");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-90), 97.0d, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-90.0d) + "'", double3 == (-90.0d));
    }

    @Test
    public void test0709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0709");
        short[] shortArray2 = new short[] { (byte) -1, (byte) 0 };
        short short3 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short4 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short5 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short6 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] { (short) -1, (short) 0 });
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
        org.junit.Assert.assertTrue("'" + short4 + "' != '" + (short) -1 + "'", short4 == (short) -1);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) 0 + "'", short6 == (short) 0);
    }

    @Test
    public void test0710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0710");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(32L, 90L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0711");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 10, 0L, (long) 10);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
    }

    @Test
    public void test0712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0712");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 100, (byte) 0, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0713");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 100, (short) (byte) 100, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test0714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0714");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) '4', (-11));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0715");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 90L, (float) '4', (float) 32);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 32.0f + "'", float3 == 32.0f);
    }

    @Test
    public void test0716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0716");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.147483647E9d);
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        java.math.RoundingMode roundingMode4 = null;
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, (int) (byte) 1, roundingMode4);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 2.147483647E9d + "'", double2 == 2.147483647E9d);
        org.junit.Assert.assertNotNull(bigDecimal5);
    }

    @Test
    public void test0717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0717");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(100, (int) (short) 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test0718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0718");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(35L, (long) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0719");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, (int) (short) 100, roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test0720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0720");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 100, (short) (byte) 10, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test0721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0721");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("", (int) ' ', roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: A blank string is not a valid number");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0722");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 0, (short) (byte) 0, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test0723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0723");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 1, (byte) 10, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 1 + "'", byte3 == (byte) 1);
    }

    @Test
    public void test0724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0724");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) -1, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0725");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", (int) (byte) -1, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0726");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) 100, (-2147483648L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0727");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (short) 10, 99L, (long) 100);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
    }

    @Test
    public void test0728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0728");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(0.0f, (float) (-10L), (float) 2L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-10.0f) + "'", float3 == (-10.0f));
    }

    @Test
    public void test0729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0729");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0730");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 32.0f);
        java.math.RoundingMode roundingMode3 = null;
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, (-11), roundingMode3);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test0731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0731");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-2147483648L), (float) (-90), (float) 2147483647L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.1474836E9f + "'", float3 == 2.1474836E9f);
    }

    @Test
    public void test0732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0732");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) '4', 10.0f, (float) 97L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test0733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0733");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-10L), (long) (-10), 1L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test0734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0734");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 10, (byte) 100, (byte) -1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test0735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0735");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) 'a', (int) (byte) 1, (-101));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test0736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0736");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(101.0f, (float) (-99), (float) (-90));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 101.0f + "'", float3 == 101.0f);
    }

    @Test
    public void test0737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0737");
        int[] intArray2 = new int[] { (byte) 10, 90 };
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int4 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int6 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int8 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int9 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int10 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] { 10, 90 });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 90 + "'", int4 == 90);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 90 + "'", int6 == 90);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 90 + "'", int8 == 90);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 90 + "'", int9 == 90);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test0738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0738");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((-1L), 101L, 90L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
    }

    @Test
    public void test0739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0739");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 90L, (double) 2.0f, (double) (-10));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 90.0d + "'", double3 == 90.0d);
    }

    @Test
    public void test0740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0740");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(1, (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0741");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", 101);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 101 + "'", int2 == 101);
    }

    @Test
    public void test0742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0742");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, (int) (short) 100, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 101);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
    }

    @Test
    public void test0743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0743");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) '#', (long) (-90));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0744");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-1.0d), (int) ' ', roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test0745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0745");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-101.0f), 0, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 1.0f);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-101.0d) + "'", double5 == (-101.0d));
    }

    @Test
    public void test0746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0746");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", 32.0f);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 32.0f + "'", float2 == 32.0f);
    }

    @Test
    public void test0747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0747");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 2147483647L, (double) 2147483647L, (double) 2.1474836E9f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483647E9d + "'", double3 == 2.147483647E9d);
    }

    @Test
    public void test0748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0748");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(97, 32, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test0749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0749");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 0L, (-101.0f), (float) 90L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 90.0f + "'", float3 == 90.0f);
    }

    @Test
    public void test0750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0750");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-10.0d));
        org.junit.Assert.assertNotNull(bigDecimal1);
    }

    @Test
    public void test0751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0751");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 90, (long) (short) 100, (-99L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test0752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0752");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 0, (-10), (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-10) + "'", int3 == (-10));
    }

    @Test
    public void test0753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0753");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 97L, (double) (byte) -1, (double) 1L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
    }

    @Test
    public void test0754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0754");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 10, (byte) -1, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test0755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0755");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 101.0f, (int) (byte) -1, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0756");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (short) 1, 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0757");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 1, (byte) 1, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0758");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("", (int) (byte) 10, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: A blank string is not a valid number");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0759");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 52L, 32.0f, (float) 'a');
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 97.0f + "'", float3 == 97.0f);
    }

    @Test
    public void test0760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0760");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", (int) (short) 100, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0761");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-10.0f), (int) (byte) 100, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0762");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 90.0f, (-11), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0763");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 2.1474836E9f);
        org.junit.Assert.assertNotNull(bigDecimal1);
    }

    @Test
    public void test0764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0764");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((-10.0f), 52.0f, 100.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test0765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0765");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(2L, (long) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0766");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-99), (-11), 32);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test0767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0767");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 0, (byte) 10, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
    }

    @Test
    public void test0768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0768");
        float[] floatArray3 = new float[] { 10L, 100, (short) -1 };
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        java.lang.Class<?> wildcardClass5 = floatArray3.getClass();
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 10.0f, 100.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + (-1.0f) + "'", float4 == (-1.0f));
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0769");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 100, 101, 97);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 101 + "'", int3 == 101);
    }

    @Test
    public void test0770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0770");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (-101.0d));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-101.0d) + "'", double2 == (-101.0d));
    }

    @Test
    public void test0771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0771");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 0.0d, 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0772");
        short[] shortArray3 = new short[] { (byte) 0, (short) 1, (byte) 100 };
        short short4 = org.apache.commons.lang3.math.NumberUtils.max(shortArray3);
        short short5 = org.apache.commons.lang3.math.NumberUtils.max(shortArray3);
        java.lang.Class<?> wildcardClass6 = shortArray3.getClass();
        org.junit.Assert.assertNotNull(shortArray3);
        org.junit.Assert.assertArrayEquals(shortArray3, new short[] { (short) 0, (short) 1, (short) 100 });
        org.junit.Assert.assertTrue("'" + short4 + "' != '" + (short) 100 + "'", short4 == (short) 100);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 100 + "'", short5 == (short) 100);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0773");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int9 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int10 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 32 + "'", int7 == 32);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 32 + "'", int8 == 32);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 32 + "'", int9 == 32);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
    }

    @Test
    public void test0774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0774");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((byte) 0, (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-100) + "'", int2 == (-100));
    }

    @Test
    public void test0775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0775");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-90), 1, (-10));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-90) + "'", int3 == (-90));
    }

    @Test
    public void test0776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0776");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", (-9));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-9) + "'", int2 == (-9));
    }

    @Test
    public void test0777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0777");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 1, (byte) 1, (byte) -1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test0778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0778");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((-9.0f), (float) 0, 1.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test0779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0779");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(0L, (long) (short) 10, (long) (byte) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
    }

    @Test
    public void test0780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0780");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 1L, 1.0f, (float) (-1L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test0781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0781");
        java.math.BigDecimal bigDecimal0 = null;
        double double1 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal0);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 0.0d + "'", double1 == 0.0d);
    }

    @Test
    public void test0782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0782");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-101.0d), (int) (byte) 100, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0783");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("", (int) (byte) 1, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: A blank string is not a valid number");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0784");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", 0L);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 0L + "'", long2 == 0L);
    }

    @Test
    public void test0785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0785");
        byte[] byteArray4 = new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        byte byte5 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray4);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        java.lang.Class<?> wildcardClass9 = byteArray4.getClass();
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 1 + "'", byte5 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) -1 + "'", byte6 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 1 + "'", byte7 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 1 + "'", byte8 == (byte) 1);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0786");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 10.0d, (int) 'a', roundingMode2);
        java.lang.Class<?> wildcardClass4 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0787");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-9), (float) 32L, (-101.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 32.0f + "'", float3 == 32.0f);
    }

    @Test
    public void test0788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0788");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) 10L);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 10.0f + "'", float2 == 10.0f);
    }

    @Test
    public void test0789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0789");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 'a', (float) 35L, (float) (-10L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-10.0f) + "'", float3 == (-10.0f));
    }

    @Test
    public void test0790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0790");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(97.0f, (-1.0f), 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 97.0f + "'", float3 == 97.0f);
    }

    @Test
    public void test0791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0791");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (byte) -1, 0L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0792");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) 0, (short) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0793");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", (long) (byte) 0);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 0L + "'", long2 == 0L);
    }

    @Test
    public void test0794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0794");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) '#', (double) 2.1474836E9f, (double) (-9));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483648E9d + "'", double3 == 2.147483648E9d);
    }

    @Test
    public void test0795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0795");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 100.0d);
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 100.0d + "'", double2 == 100.0d);
    }

    @Test
    public void test0796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0796");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) -1, (byte) 0, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test0797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0797");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-90.0d));
        org.junit.Assert.assertNotNull(bigDecimal1);
    }

    @Test
    public void test0798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0798");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (short) 100, 2.147483647E9d, (double) 32.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483647E9d + "'", double3 == 2.147483647E9d);
    }

    @Test
    public void test0799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0799");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 10, (short) -1, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test0800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0800");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 90L, (double) (-1.0f), 1.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 90.0d + "'", double3 == 90.0d);
    }

    @Test
    public void test0801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0801");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 90.0f, 1, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (-1L));
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 90.0d + "'", double5 == 90.0d);
    }

    @Test
    public void test0802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0802");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) '4', 10L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0803");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) ' ');
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 32.0d + "'", double2 == 32.0d);
    }

    @Test
    public void test0804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0804");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(90.0f, 0.0f, (float) 101L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test0805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0805");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (-10.0d));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-10.0d) + "'", double2 == (-10.0d));
    }

    @Test
    public void test0806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0806");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", 0L);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 0L + "'", long2 == 0L);
    }

    @Test
    public void test0807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0807");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) 0, 35L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0808");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (byte) -1, 101L, (-99L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-99L) + "'", long3 == (-99L));
    }

    @Test
    public void test0809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0809");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 10, (long) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0810");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 0, (short) 10, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test0811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0811");
        double[] doubleArray3 = new double[] { '#', 32.0d, 90 };
        double double4 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double5 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double7 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double8 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double9 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 35.0d, 32.0d, 90.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 32.0d + "'", double4 == 32.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 90.0d + "'", double5 == 90.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 90.0d + "'", double6 == 90.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 90.0d + "'", double7 == 90.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 32.0d + "'", double8 == 32.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 32.0d + "'", double9 == 32.0d);
    }

    @Test
    public void test0812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0812");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 0, (short) (byte) 1, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test0813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0813");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((-10.0f), (float) 99L, (float) (short) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test0814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0814");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int9 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int10 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int11 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int12 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 32 + "'", int7 == 32);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 32 + "'", int9 == 32);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 32 + "'", int10 == 32);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 32 + "'", int12 == 32);
    }

    @Test
    public void test0815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0815");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) -1, (byte) -1, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test0816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0816");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) 10, (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-90) + "'", int2 == (-90));
    }

    @Test
    public void test0817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0817");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-2.1474836E9f), (double) 90, (-10.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 90.0d + "'", double3 == 90.0d);
    }

    @Test
    public void test0818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0818");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 100, (byte) 0, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0819");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(0.0f, 10.0f, 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test0820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0820");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) 10, (short) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0821");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-11.0f), (double) 52, (double) 10.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-11.0d) + "'", double3 == (-11.0d));
    }

    @Test
    public void test0822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0822");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f, (int) (byte) 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0823");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((-100.0d), 10.0d, 32.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
    }

    @Test
    public void test0824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0824");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-99L), (long) (-10));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0825");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((-10L), (long) '#', (long) '#');
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-10L) + "'", long3 == (-10L));
    }

    @Test
    public void test0826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0826");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (short) 1, 10, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test0827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0827");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) 1, (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-9) + "'", int2 == (-9));
    }

    @Test
    public void test0828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0828");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((-99.0d), (double) (short) 1, (double) 10);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
    }

    @Test
    public void test0829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0829");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 100, (byte) -1, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test0830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0830");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-1), (-9.0f), (-10.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-10.0f) + "'", float3 == (-10.0f));
    }

    @Test
    public void test0831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0831");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) 100, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0832");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) 35L);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 35.0f + "'", float2 == 35.0f);
    }

    @Test
    public void test0833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0833");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 10, (-101), 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-101) + "'", int3 == (-101));
    }

    @Test
    public void test0834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0834");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) '#', 2.1474836E9f, (float) 0L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test0835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0835");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-2.147483648E9d), 1, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0836");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(97.0f, (float) 2147483647L, (float) 97L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 97.0f + "'", float3 == 97.0f);
    }

    @Test
    public void test0837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0837");
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) 1, (byte) 10, (byte) 10, (byte) 100 };
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte11 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte12 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) 1, (byte) 10, (byte) 10, (byte) 100 });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 0 + "'", byte6 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 0 + "'", byte7 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 100 + "'", byte8 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) 100 + "'", byte9 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) 100 + "'", byte10 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 0 + "'", byte11 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte12 + "' != '" + (byte) 0 + "'", byte12 == (byte) 0);
    }

    @Test
    public void test0838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0838");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) 1, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0839");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 0.0d, (int) (byte) 10, roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test0840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0840");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 32.0d, (-11), roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal5);
    }

    @Test
    public void test0841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0841");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 10, (short) (byte) 0, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test0842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0842");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 10.0f, (double) (byte) 10, 10.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
    }

    @Test
    public void test0843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0843");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(101, 99, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 99 + "'", int3 == 99);
    }

    @Test
    public void test0844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0844");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-101.0d));
        org.junit.Assert.assertNotNull(bigDecimal1);
    }

    @Test
    public void test0845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0845");
        long[] longArray6 = new long[] { 2147483647L, '#', (-101), 90, (short) 10, (-2147483648L) };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long10 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long11 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long12 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long13 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long14 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        java.lang.Class<?> wildcardClass15 = longArray6.getClass();
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new long[] { 2147483647L, 35L, (-101L), 90L, 10L, (-2147483648L) });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-2147483648L) + "'", long7 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-2147483648L) + "'", long8 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 2147483647L + "'", long9 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + (-2147483648L) + "'", long10 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 2147483647L + "'", long11 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 2147483647L + "'", long12 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + (-2147483648L) + "'", long13 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 2147483647L + "'", long14 == 2147483647L);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test0846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0846");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 1, (float) (byte) 0, 32.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 32.0f + "'", float3 == 32.0f);
    }

    @Test
    public void test0847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0847");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 0, (int) (byte) 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0848");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(101L, (long) 32, 101L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32L + "'", long3 == 32L);
    }

    @Test
    public void test0849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0849");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 'a', 0L, (long) (-10));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-10L) + "'", long3 == (-10L));
    }

    @Test
    public void test0850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0850");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0851");
        long[] longArray4 = new long[] { (short) 1, (byte) 10, (byte) -1, (byte) 10 };
        long long5 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long6 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long7 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        long long8 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, (-1L), 10L });
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10L + "'", long7 == 10L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
    }

    @Test
    public void test0852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0852");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 10.0f, (int) (byte) 1, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 99);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 10.0d + "'", double5 == 10.0d);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test0853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0853");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (short) 10, (double) (-1L), (double) (-100.0f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
    }

    @Test
    public void test0854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0854");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) 100, (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 90 + "'", int2 == 90);
    }

    @Test
    public void test0855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0855");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(90, 90, 99);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 90 + "'", int3 == 90);
    }

    @Test
    public void test0856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0856");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-100), (float) (byte) -1, 97.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-100.0f) + "'", float3 == (-100.0f));
    }

    @Test
    public void test0857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0857");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (-101), (long) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0858");
        long[] longArray6 = new long[] { 2147483647L, '#', (-101), 90, (short) 10, (-2147483648L) };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long10 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long11 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long12 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long13 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long14 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long15 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new long[] { 2147483647L, 35L, (-101L), 90L, 10L, (-2147483648L) });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-2147483648L) + "'", long7 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-2147483648L) + "'", long8 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 2147483647L + "'", long9 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + (-2147483648L) + "'", long10 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 2147483647L + "'", long11 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 2147483647L + "'", long12 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + (-2147483648L) + "'", long13 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + (-2147483648L) + "'", long14 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + (-2147483648L) + "'", long15 == (-2147483648L));
    }

    @Test
    public void test0859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0859");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, (int) (short) 100, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        java.math.RoundingMode roundingMode6 = null;
        java.math.BigDecimal bigDecimal7 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (int) '#', roundingMode6);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal7);
    }

    @Test
    public void test0860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0860");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 0, (byte) 0, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0861");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) ' ', 32L, 0L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32L + "'", long3 == 32L);
    }

    @Test
    public void test0862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0862");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (byte) 1, 90L, 101L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 101L + "'", long3 == 101L);
    }

    @Test
    public void test0863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0863");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (-101), 97L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0864");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) 100, (short) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 101 + "'", int2 == 101);
    }

    @Test
    public void test0865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0865");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", 2.147483647E9d);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 2.147483647E9d + "'", double2 == 2.147483647E9d);
    }

    @Test
    public void test0866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0866");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int9 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int10 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 32 + "'", int7 == 32);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 32 + "'", int8 == 32);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 32 + "'", int9 == 32);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 32 + "'", int10 == 32);
    }

    @Test
    public void test0867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0867");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal2);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test0868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0868");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max(2.147483647E9d, (double) 2147483647L, (double) 0);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483647E9d + "'", double3 == 2.147483647E9d);
    }

    @Test
    public void test0869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0869");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 100, (short) 100, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test0870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0870");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 10.0f, (int) (byte) 100, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (int) (short) 0, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test0871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0871");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 35.0f, (double) (short) 0, (double) 52);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test0872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0872");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) -1, 100L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0873");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-101.0f), (-101), roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
    }

    @Test
    public void test0874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0874");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(2147483647L, (long) (short) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0875");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", 101.0f);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 101.0f + "'", float2 == 101.0f);
    }

    @Test
    public void test0876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0876");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (byte) 0, 99L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0877");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", (long) (-101));
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + (-101L) + "'", long2 == (-101L));
    }

    @Test
    public void test0878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0878");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d);
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal2);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
    }

    @Test
    public void test0879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0879");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 100, (short) (byte) 0, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0880");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) 0, (short) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-10) + "'", int2 == (-10));
    }

    @Test
    public void test0881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0881");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 32, (double) 2.1474836E9f, (double) (byte) 1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
    }

    @Test
    public void test0882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0882");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((-11.0d), (double) (byte) -1, (-99.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-99.0d) + "'", double3 == (-99.0d));
    }

    @Test
    public void test0883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0883");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-100.0f));
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-100.0d) + "'", double2 == (-100.0d));
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0884");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) -1, (short) 10, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test0885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0885");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("", 99, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: A blank string is not a valid number");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0886");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((-1.0f), 52.0f, (float) (short) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test0887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0887");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (byte) 100, 2L, (long) (-10));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-10L) + "'", long3 == (-10L));
    }

    @Test
    public void test0888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0888");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 0, (short) (byte) -1, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test0889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0889");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (short) 10, (-11), (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-11) + "'", int3 == (-11));
    }

    @Test
    public void test0890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0890");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", 2L);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 2L + "'", long2 == 2L);
    }

    @Test
    public void test0891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0891");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (-10.0f));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-10.0f) + "'", float2 == (-10.0f));
    }

    @Test
    public void test0892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0892");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("hi!", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0893");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) 1.0f);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 1.0d + "'", double2 == 1.0d);
    }

    @Test
    public void test0894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0894");
        float[] floatArray3 = new float[] { 10L, 100, (short) -1 };
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float5 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float6 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float7 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float8 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float9 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float10 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 10.0f, 100.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + (-1.0f) + "'", float4 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float5 + "' != '" + 100.0f + "'", float5 == 100.0f);
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + 100.0f + "'", float6 == 100.0f);
        org.junit.Assert.assertTrue("'" + float7 + "' != '" + 100.0f + "'", float7 == 100.0f);
        org.junit.Assert.assertTrue("'" + float8 + "' != '" + (-1.0f) + "'", float8 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float9 + "' != '" + 100.0f + "'", float9 == 100.0f);
        org.junit.Assert.assertTrue("'" + float10 + "' != '" + (-1.0f) + "'", float10 == (-1.0f));
    }

    @Test
    public void test0895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0895");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) (-10L));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-10.0d) + "'", double2 == (-10.0d));
    }

    @Test
    public void test0896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0896");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (short) -1, (-9));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0897");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) -1, (int) (byte) 0, (-10));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0898");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 0, (short) 1, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0899");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 1, (byte) 1, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 1 + "'", byte3 == (byte) 1);
    }

    @Test
    public void test0900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0900");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", (-10), roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0901");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-1.0f), 10, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0902");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) -1, (short) (byte) 1, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test0903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0903");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.147483648E9d, 97, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0904");
        short[] shortArray6 = new short[] { (byte) 10, (short) 100, (short) 10, (byte) -1, (short) 1, (byte) 1 };
        short short7 = org.apache.commons.lang3.math.NumberUtils.min(shortArray6);
        short short8 = org.apache.commons.lang3.math.NumberUtils.min(shortArray6);
        short short9 = org.apache.commons.lang3.math.NumberUtils.max(shortArray6);
        short short10 = org.apache.commons.lang3.math.NumberUtils.min(shortArray6);
        short short11 = org.apache.commons.lang3.math.NumberUtils.max(shortArray6);
        short short12 = org.apache.commons.lang3.math.NumberUtils.min(shortArray6);
        java.lang.Class<?> wildcardClass13 = shortArray6.getClass();
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) 10, (short) 100, (short) 10, (short) -1, (short) 1, (short) 1 });
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) -1 + "'", short8 == (short) -1);
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) 100 + "'", short9 == (short) 100);
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) -1 + "'", short10 == (short) -1);
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) 100 + "'", short11 == (short) 100);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) -1 + "'", short12 == (short) -1);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0905");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 100, (short) 0, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test0906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0906");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 0, (byte) 1, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0907");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 100, (byte) 100, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0908");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(35L, (long) (short) 100, 32L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test0909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0909");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int9 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int10 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int11 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int12 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int13 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 32 + "'", int7 == 32);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 32 + "'", int9 == 32);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 32 + "'", int10 == 32);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 100 + "'", int12 == 100);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
    }

    @Test
    public void test0910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0910");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 0, (short) -1, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test0911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0911");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(99, (int) (byte) -1, (-100));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-100) + "'", int3 == (-100));
    }

    @Test
    public void test0912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0912");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) 99L);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 99.0f + "'", float2 == 99.0f);
    }

    @Test
    public void test0913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0913");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) ' ', (long) (-90), 2147483647L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 2147483647L + "'", long3 == 2147483647L);
    }

    @Test
    public void test0914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0914");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 0, 97.0f, (float) 35L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test0915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0915");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-2147483648L), (float) 100L, (float) 100L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-2.1474836E9f) + "'", float3 == (-2.1474836E9f));
    }

    @Test
    public void test0916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0916");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) (-9));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-9.0d) + "'", double2 == (-9.0d));
    }

    @Test
    public void test0917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0917");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 10, (byte) 0, (byte) -1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
    }

    @Test
    public void test0918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0918");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (-1.0f));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-1.0f) + "'", float2 == (-1.0f));
    }

    @Test
    public void test0919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0919");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) '#', 0L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0920");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(1L, (long) 99, 0L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 99L + "'", long3 == 99L);
    }

    @Test
    public void test0921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0921");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", (long) '4');
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 52L + "'", long2 == 52L);
    }

    @Test
    public void test0922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0922");
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) 1, (byte) 10, (byte) 10, (byte) 100 };
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) 1, (byte) 10, (byte) 10, (byte) 100 });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 0 + "'", byte6 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 100 + "'", byte7 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 0 + "'", byte8 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) 0 + "'", byte9 == (byte) 0);
    }

    @Test
    public void test0923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0923");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", 1, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0924");
        int[] intArray2 = new int[] { (byte) 10, 90 };
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int4 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int6 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int9 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int10 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int11 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int12 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] { 10, 90 });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 90 + "'", int4 == 90);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 90 + "'", int6 == 90);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 90 + "'", int9 == 90);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 90 + "'", int10 == 90);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 90 + "'", int12 == 90);
    }

    @Test
    public void test0925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0925");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) 'a', 32, 90);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test0926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0926");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 0L, (float) (short) 100, 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test0927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0927");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 2.1474836E9f, (double) 90, 1.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483648E9d + "'", double3 == 2.147483648E9d);
    }

    @Test
    public void test0928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0928");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-10), (-99), (-101));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-10) + "'", int3 == (-10));
    }

    @Test
    public void test0929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0929");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", (long) '#');
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 35L + "'", long2 == 35L);
    }

    @Test
    public void test0930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0930");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 32.0d, 0, roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test0931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0931");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-9), (-99.0f), (float) 97);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-99.0f) + "'", float3 == (-99.0f));
    }

    @Test
    public void test0932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0932");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (-101.0f));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-101.0f) + "'", float2 == (-101.0f));
    }

    @Test
    public void test0933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0933");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 100.0d, 10, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (int) '4', roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test0934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0934");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 0, (short) (byte) 10, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test0935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0935");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 'a', (-100L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0936");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 32.0f);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) 99.0f);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 32.0d + "'", double3 == 32.0d);
    }

    @Test
    public void test0937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0937");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.147483647E9d, 1, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0938");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) 100, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test0939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0939");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 10.0f, (int) (byte) 1, roundingMode2);
        java.lang.Class<?> wildcardClass4 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0940");
        long[] longArray4 = new long[] { (short) 1, (byte) 10, (byte) -1, (byte) 10 };
        long long5 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        java.lang.Class<?> wildcardClass6 = longArray4.getClass();
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, (-1L), 10L });
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0941");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 100, (short) 1, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0942");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 0, (short) (byte) 10, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test0943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0943");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-11), (double) 2L, 100.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 100.0d + "'", double3 == 100.0d);
    }

    @Test
    public void test0944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0944");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-10), 0, (-101));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0945");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-99.0d), (int) (short) 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0946");
        long[] longArray6 = new long[] { (-99L), '4', (byte) 10, (short) -1, ' ', ' ' };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new long[] { (-99L), 52L, 10L, (-1L), 32L, 32L });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-99L) + "'", long7 == (-99L));
    }

    @Test
    public void test0947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0947");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 2, (double) (-9.0f), (double) '4');
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test0948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0948");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) ' ', (int) (short) 100, 32);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test0949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0949");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(0.0f, 97.0f, (float) (-1L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test0950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0950");
        float[] floatArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            float float1 = org.apache.commons.lang3.math.NumberUtils.max(floatArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: array");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0951");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 99, (double) (byte) 100, (double) '4');
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 52.0d + "'", double3 == 52.0d);
    }

    @Test
    public void test0952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0952");
        long[] longArray6 = new long[] { 2147483647L, '#', (-101), 90, (short) 10, (-2147483648L) };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long8 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        java.lang.Class<?> wildcardClass9 = longArray6.getClass();
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new long[] { 2147483647L, 35L, (-101L), 90L, 10L, (-2147483648L) });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-2147483648L) + "'", long7 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 2147483647L + "'", long8 == 2147483647L);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0953");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 101, (long) (byte) 0, (long) 52);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
    }

    @Test
    public void test0954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0954");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 100, (long) (-9), (long) (-90));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-90L) + "'", long3 == (-90L));
    }

    @Test
    public void test0955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0955");
        long[] longArray6 = new long[] { 2147483647L, '#', (-101), 90, (short) 10, (-2147483648L) };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long8 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new long[] { 2147483647L, 35L, (-101L), 90L, 10L, (-2147483648L) });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-2147483648L) + "'", long7 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 2147483647L + "'", long8 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 2147483647L + "'", long9 == 2147483647L);
    }

    @Test
    public void test0956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0956");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 1.0d);
        java.math.RoundingMode roundingMode3 = null;
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, 101, roundingMode3);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test0957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0957");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) 1);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 1.0f + "'", float2 == 1.0f);
    }

    @Test
    public void test0958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0958");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) 10, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-90) + "'", int2 == (-90));
    }

    @Test
    public void test0959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0959");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("hi!", (-99));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-99) + "'", int2 == (-99));
    }

    @Test
    public void test0960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0960");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((byte) 1, (byte) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 2 + "'", int2 == 2);
    }

    @Test
    public void test0961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0961");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-100.0f), (int) 'a', roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0962");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-99L), (-99L), (long) 2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 2L + "'", long3 == 2L);
    }

    @Test
    public void test0963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0963");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-1.0d), (int) ' ', roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, 90.0d);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-1.0d) + "'", double5 == (-1.0d));
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test0964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0964");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (short) -1, (long) (short) 1, (long) '#');
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
    }

    @Test
    public void test0965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0965");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, (int) '4', roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0966");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(52L, (-1L), 32L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52L + "'", long3 == 52L);
    }

    @Test
    public void test0967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0967");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) '4');
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 52.0f + "'", float2 == 52.0f);
    }

    @Test
    public void test0968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0968");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 10, (byte) 0, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test0969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0969");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(0L, (long) 10, 97L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
    }

    @Test
    public void test0970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0970");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 0.0d, (-99), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0971");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int9 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int10 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 32 + "'", int8 == 32);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 32 + "'", int9 == 32);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 32 + "'", int10 == 32);
    }

    @Test
    public void test0972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0972");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 10, (short) -1, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test0973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0973");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", (-11), roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0974");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) 'a');
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 97.0f + "'", float2 == 97.0f);
    }

    @Test
    public void test0975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0975");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 0L, (double) (-11), (double) 100L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-11.0d) + "'", double3 == (-11.0d));
    }

    @Test
    public void test0976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0976");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-100), (long) (byte) 1, 35L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-100L) + "'", long3 == (-100L));
    }

    @Test
    public void test0977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0977");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-100L), (long) 90);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0978");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 0, (byte) -1, (byte) -1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test0979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0979");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 100L, (float) 90L, 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test0980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0980");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 100, (short) (byte) 100, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0981");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 1, (short) 100, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0982");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 1, (float) 100L, (float) (byte) -1);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test0983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0983");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-9L), (long) (-90), (long) 1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test0984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0984");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 52, (float) (byte) -1, 97.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 97.0f + "'", float3 == 97.0f);
    }

    @Test
    public void test0985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0985");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) '#', 52L, (long) (short) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52L + "'", long3 == 52L);
    }

    @Test
    public void test0986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0986");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) 32L);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 32.0f + "'", float2 == 32.0f);
    }

    @Test
    public void test0987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0987");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 0, (short) 0, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test0988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0988");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) (byte) 1, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test0989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0989");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (byte) 1, (double) 100, (double) (byte) 100);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
    }

    @Test
    public void test0990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0990");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-101.0f), (-101), roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test0991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0991");
        float[] floatArray3 = new float[] { 10L, 100, (short) -1 };
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float5 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float6 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float7 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float8 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float9 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float10 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float11 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float12 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 10.0f, 100.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + (-1.0f) + "'", float4 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float5 + "' != '" + (-1.0f) + "'", float5 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + (-1.0f) + "'", float6 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float7 + "' != '" + (-1.0f) + "'", float7 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float8 + "' != '" + 100.0f + "'", float8 == 100.0f);
        org.junit.Assert.assertTrue("'" + float9 + "' != '" + (-1.0f) + "'", float9 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float10 + "' != '" + 100.0f + "'", float10 == 100.0f);
        org.junit.Assert.assertTrue("'" + float11 + "' != '" + 100.0f + "'", float11 == 100.0f);
        org.junit.Assert.assertTrue("'" + float12 + "' != '" + 100.0f + "'", float12 == 100.0f);
    }

    @Test
    public void test0992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0992");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(0L, 90L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0993");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(35L, (long) (byte) -1, 0L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
    }

    @Test
    public void test0994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0994");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-10.0f), (int) (byte) 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test0995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0995");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) 2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5);
        double double7 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal5);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 1.0d + "'", double4 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal5);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 1.0d + "'", double7 == 1.0d);
    }

    @Test
    public void test0996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0996");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 0, (-10), (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-10) + "'", int3 == (-10));
    }

    @Test
    public void test0997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0997");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) 32L);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 32.0d + "'", double2 == 32.0d);
    }

    @Test
    public void test0998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0998");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 10, (short) 100, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test0999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test0999");
        double[] doubleArray4 = new double[] { 'a', (byte) 1, 97, (short) 0 };
        double double5 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray4);
        double double6 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray4);
        double double7 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray4);
        double double8 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray4);
        org.junit.Assert.assertNotNull(doubleArray4);
        org.junit.Assert.assertArrayEquals(doubleArray4, new double[] { 97.0d, 1.0d, 97.0d, 0.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 97.0d + "'", double5 == 97.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 97.0d + "'", double6 == 97.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 97.0d + "'", double7 == 97.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 97.0d + "'", double8 == 97.0d);
    }

    @Test
    public void test1000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest1.test1000");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 97L, (float) '#', (float) (byte) -1);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }
}

