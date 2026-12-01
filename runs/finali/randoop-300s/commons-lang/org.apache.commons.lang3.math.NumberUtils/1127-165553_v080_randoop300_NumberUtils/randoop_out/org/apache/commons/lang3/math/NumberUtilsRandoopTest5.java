package org.apache.commons.lang3.math;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class NumberUtilsRandoopTest5 {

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
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02501");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 2L, 101.0f, (float) 10L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 101.0f + "'", float3 == 101.0f);
    }

    @Test
    public void test02502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02502");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", (long) (short) 10);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 10L + "'", long2 == 10L);
    }

    @Test
    public void test02503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02503");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 10, (short) 10, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test02504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02504");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(90, 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02505");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 0, (short) 0, (short) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test02506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02506");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-99), (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02507");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(35L, (long) 'a', (long) ' ');
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32L + "'", long3 == 32L);
    }

    @Test
    public void test02508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02508");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(97, (-99), (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02509");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(101, (int) (short) 10, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 101 + "'", int3 == 101);
    }

    @Test
    public void test02510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02510");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (byte) 0, (double) 10.0f, (double) ' ');
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 32.0d + "'", double3 == 32.0d);
    }

    @Test
    public void test02511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02511");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-2), 0.0f, (float) (-2147483648L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test02512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02512");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (short) 100, 0.0f, (float) 2);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test02513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02513");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 35, (-101L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02514");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 99.0d, (-11), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02515");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", (-100L));
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + (-100L) + "'", long2 == (-100L));
    }

    @Test
    public void test02516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02516");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 'a', (long) 9);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02517");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 32, (long) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02518");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 35.0f, 10, roundingMode2);
        java.lang.Class<?> wildcardClass4 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test02519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02519");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-11L), (long) 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02520");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) (byte) 1, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02521");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 100, (short) (byte) 10, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test02522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02522");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((-9.0d), (double) 'a', 32.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
    }

    @Test
    public void test02523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02523");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max(0.0d, (double) 2.0f, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.0d + "'", double3 == 2.0d);
    }

    @Test
    public void test02524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02524");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 101, (double) 1.0f, (double) (-101L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 101.0d + "'", double3 == 101.0d);
    }

    @Test
    public void test02525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02525");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", (long) 9);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 9L + "'", long2 == 9L);
    }

    @Test
    public void test02526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02526");
        double[] doubleArray3 = new double[] { '#', 32.0d, 90 };
        double double4 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double5 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double7 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double8 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        java.lang.Class<?> wildcardClass9 = doubleArray3.getClass();
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 35.0d, 32.0d, 90.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 32.0d + "'", double4 == 32.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 90.0d + "'", double5 == 90.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 90.0d + "'", double6 == 90.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 90.0d + "'", double7 == 90.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 32.0d + "'", double8 == 32.0d);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test02527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02527");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 9.0f, (-90), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02528");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 100, (short) (byte) 0, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test02529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02529");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-90), (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02530");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-11.0f), 11, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-11.0d) + "'", double5 == (-11.0d));
    }

    @Test
    public void test02531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02531");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) (byte) 1, (short) (byte) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02532");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(52, (-101), 97);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-101) + "'", int3 == (-101));
    }

    @Test
    public void test02533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02533");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) -1, (byte) 10, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test02534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02534");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 11L, (double) 2.0f, (double) (-90));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 11.0d + "'", double3 == 11.0d);
    }

    @Test
    public void test02535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02535");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 90.0d, (int) (byte) 10, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02536");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) -1, 11.0f, (float) 35L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test02537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02537");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-9), (-90));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02538");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(0L, (long) (-10), (-2L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
    }

    @Test
    public void test02539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02539");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 90.0f, (double) 35.0f, (double) (short) -1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 90.0d + "'", double3 == 90.0d);
    }

    @Test
    public void test02540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02540");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(35L, (long) 99, 2147483647L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
    }

    @Test
    public void test02541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02541");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) (-90));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-90.0d) + "'", double2 == (-90.0d));
    }

    @Test
    public void test02542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02542");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 9, (long) (-90), 99L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-90L) + "'", long3 == (-90L));
    }

    @Test
    public void test02543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02543");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 11, (long) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02544");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(2L, (-90L), (-2147483648L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-2147483648L) + "'", long3 == (-2147483648L));
    }

    @Test
    public void test02545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02545");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 2.1474836E9f, 11, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02546");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, (int) '4', roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 99.0f);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
    }

    @Test
    public void test02547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02547");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-1.0f), 97.0d, (double) 35);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
    }

    @Test
    public void test02548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02548");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) ' ', 99, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test02549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02549");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (byte) 10, (long) (-90), (long) 11);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-90L) + "'", long3 == (-90L));
    }

    @Test
    public void test02550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02550");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) '4', (long) ' ', (long) (byte) 100);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32L + "'", long3 == 32L);
    }

    @Test
    public void test02551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02551");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) '4', (double) 52.0f, (-2.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-2.0d) + "'", double3 == (-2.0d));
    }

    @Test
    public void test02552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02552");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (-1), (-99L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02553");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (byte) 10, 0.0d, (double) 101);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 101.0d + "'", double3 == 101.0d);
    }

    @Test
    public void test02554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02554");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (byte) -1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test02555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02555");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 90L, (float) 100L, (float) (short) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02556");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 0, (float) (-90L), (float) 52L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-90.0f) + "'", float3 == (-90.0f));
    }

    @Test
    public void test02557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02557");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) 100.0f);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 100.0d + "'", double2 == 100.0d);
    }

    @Test
    public void test02558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02558");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((-99.0d), (double) 90L, (double) (-100L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
    }

    @Test
    public void test02559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02559");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) -1, (byte) 1, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test02560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02560");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-11), (int) (short) 100, 99);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02561");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 10L, (float) 35L, 101.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test02562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02562");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 0.0d, 101, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 101, roundingMode5);
        java.math.BigDecimal bigDecimal7 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal6);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertNotNull(bigDecimal7);
    }

    @Test
    public void test02563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02563");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 100, (int) (short) 10, (-90));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02564");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 'a', (long) (-10), (long) 52);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-10L) + "'", long3 == (-10L));
    }

    @Test
    public void test02565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02565");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 101, (-100L), 11L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 101L + "'", long3 == 101L);
    }

    @Test
    public void test02566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02566");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(0, (-99), 101);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 101 + "'", int3 == 101);
    }

    @Test
    public void test02567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02567");
        long[] longArray4 = new long[] { (short) 1, (byte) 10, (byte) -1, (byte) 10 };
        long long5 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long6 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        long long7 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        long long8 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        long long9 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long10 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        java.lang.Class<?> wildcardClass11 = longArray4.getClass();
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, (-1L), 10L });
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10L + "'", long6 == 10L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10L + "'", long7 == 10L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + (-1L) + "'", long9 == (-1L));
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test02568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02568");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 2.1474836E9f);
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        java.math.RoundingMode roundingMode4 = null;
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, 90, roundingMode4);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 2.147483648E9d + "'", double2 == 2.147483648E9d);
        org.junit.Assert.assertNotNull(bigDecimal5);
    }

    @Test
    public void test02569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02569");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 100, 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02570");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 2147483647L, (double) (-10.0f), (double) (-2147483648L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-2.147483648E9d) + "'", double3 == (-2.147483648E9d));
    }

    @Test
    public void test02571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02571");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", 11.0d);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 11.0d + "'", double2 == 11.0d);
    }

    @Test
    public void test02572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02572");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 35L, (float) 9L, (float) (short) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02573");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) 90);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 90.0f + "'", float2 == 90.0f);
    }

    @Test
    public void test02574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02574");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 90, (float) 100L, (float) 52);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02575");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(52L, (long) 9, (long) 99);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 9L + "'", long3 == 9L);
    }

    @Test
    public void test02576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02576");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) 100L);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 100.0d + "'", double2 == 100.0d);
    }

    @Test
    public void test02577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02577");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 10, (long) 90);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02578");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, 2, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 'a');
        double double7 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 1);
        double double9 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (short) 100);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 0.0d + "'", double7 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test02579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02579");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        java.lang.Class<?> wildcardClass2 = bigDecimal1.getClass();
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test02580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02580");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(1, (int) '4', (-99));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test02581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02581");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(52L, (-2L), (long) (byte) 1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-2L) + "'", long3 == (-2L));
    }

    @Test
    public void test02582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02582");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-99), (int) (short) 10, 32);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test02583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02583");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-99), 101);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02584");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) 2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) (-90L));
        java.math.BigDecimal bigDecimal7 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        double double8 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal4);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 1.0d + "'", double6 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal7);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 1.0d + "'", double8 == 1.0d);
    }

    @Test
    public void test02585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02585");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) (byte) -1);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-1.0f) + "'", float2 == (-1.0f));
    }

    @Test
    public void test02586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02586");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (-10.0d));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-10.0d) + "'", double2 == (-10.0d));
    }

    @Test
    public void test02587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02587");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(97L, (long) (-90), 32L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-90L) + "'", long3 == (-90L));
    }

    @Test
    public void test02588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02588");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", 101L);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 101L + "'", long2 == 101L);
    }

    @Test
    public void test02589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02589");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(11L, 0L, (long) 9);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 11L + "'", long3 == 11L);
    }

    @Test
    public void test02590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02590");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 52.0f, (double) (-99), (double) 101);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 101.0d + "'", double3 == 101.0d);
    }

    @Test
    public void test02591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02591");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-2), (int) 'a', (-90));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test02592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02592");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 90.0f, (-90), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02593");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(97L, (long) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02594");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (short) 10, (-9));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02595");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max(100.0d, (double) 35L, (double) 11);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 100.0d + "'", double3 == 100.0d);
    }

    @Test
    public void test02596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02596");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 0, (short) (byte) 1, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test02597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02597");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 1, (byte) 100, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test02598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02598");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) (-101.0f));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-101.0d) + "'", double2 == (-101.0d));
    }

    @Test
    public void test02599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02599");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 10, (byte) 1, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
    }

    @Test
    public void test02600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02600");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((-11.0f), (-10.0f), (float) 11L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 11.0f + "'", float3 == 11.0f);
    }

    @Test
    public void test02601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02601");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((-1.0d), (-99.0d), 97.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
    }

    @Test
    public void test02602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02602");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-2), (-9.0f), 35.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 35.0f + "'", float3 == 35.0f);
    }

    @Test
    public void test02603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02603");
        short[] shortArray2 = new short[] { (byte) -1, (byte) 0 };
        short short3 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short4 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short5 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short6 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short7 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short8 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short9 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] { (short) -1, (short) 0 });
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
        org.junit.Assert.assertTrue("'" + short4 + "' != '" + (short) -1 + "'", short4 == (short) -1);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 0 + "'", short5 == (short) 0);
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) 0 + "'", short8 == (short) 0);
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) -1 + "'", short9 == (short) -1);
    }

    @Test
    public void test02604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02604");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(35, (int) (byte) 100, (-9));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-9) + "'", int3 == (-9));
    }

    @Test
    public void test02605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02605");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-10L), (double) (-99L), 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test02606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02606");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (byte) 10, (-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02607");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((-90L), (long) (-10), 0L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-90L) + "'", long3 == (-90L));
    }

    @Test
    public void test02608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02608");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(52.0f, (float) (-100), (float) 99L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 99.0f + "'", float3 == 99.0f);
    }

    @Test
    public void test02609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02609");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, (-101), roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (-9.0f));
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02610");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (short) 10, (float) (short) 10, (float) 90);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test02611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02611");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-11), (-10));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02612");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-11), (int) (short) 100, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02613");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) -1, (short) 0, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test02614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02614");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 10L, (float) 101, (float) 32L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test02615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02615");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(11, (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02616");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 97 + "'", int2 == 97);
    }

    @Test
    public void test02617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02617");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (byte) 10, 100.0f, (float) (-2L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02618");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(1L, (long) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02619");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0);
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
    }

    @Test
    public void test02620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02620");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(101, (-2));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02621");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 100.0f, (double) 52L, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test02622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02622");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(97, 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02623");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (-1.0f));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-1.0f) + "'", float2 == (-1.0f));
    }

    @Test
    public void test02624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02624");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", 11, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02625");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) (byte) 100, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02626");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-11), 9, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-11) + "'", int3 == (-11));
    }

    @Test
    public void test02627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02627");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) 10, (short) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 11 + "'", int2 == 11);
    }

    @Test
    public void test02628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02628");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) 2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5);
        java.math.BigDecimal bigDecimal7 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5);
        java.math.BigDecimal bigDecimal8 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal7);
        double double9 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal7);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 1.0d + "'", double4 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal5);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertNotNull(bigDecimal7);
        org.junit.Assert.assertNotNull(bigDecimal8);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0d + "'", double9 == 1.0d);
    }

    @Test
    public void test02629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02629");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-90), (float) 2L, (-2.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.0f + "'", float3 == 2.0f);
    }

    @Test
    public void test02630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02630");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 52, 100L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02631");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) '#', (-100), (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
    }

    @Test
    public void test02632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02632");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(9L, (long) (byte) 1, 11L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test02633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02633");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 100, (short) (byte) 10, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test02634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02634");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(2147483647L, (long) 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02635");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) (-9.0f));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-9.0d) + "'", double2 == (-9.0d));
    }

    @Test
    public void test02636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02636");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) 'a', (int) (short) 10, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test02637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02637");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 10, (int) (byte) 100, 11);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test02638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02638");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 52.0f, (double) 100.0f, (double) 2L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.0d + "'", double3 == 2.0d);
    }

    @Test
    public void test02639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02639");
        double[] doubleArray2 = new double[] { 10L, 100.0f };
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double6 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double7 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double8 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double9 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double10 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double11 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        java.lang.Class<?> wildcardClass12 = doubleArray2.getClass();
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] { 10.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 100.0d + "'", double4 == 100.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 10.0d + "'", double5 == 10.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 10.0d + "'", double7 == 10.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 10.0d + "'", double8 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 100.0d + "'", double9 == 100.0d);
        org.junit.Assert.assertTrue("'" + double10 + "' != '" + 10.0d + "'", double10 == 10.0d);
        org.junit.Assert.assertTrue("'" + double11 + "' != '" + 10.0d + "'", double11 == 10.0d);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test02640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02640");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) (-2.1474836E9f));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-2.147483648E9d) + "'", double2 == (-2.147483648E9d));
    }

    @Test
    public void test02641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02641");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-9L), (double) (short) 1, (double) 0.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test02642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02642");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, 2, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 'a');
        double double7 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 1);
        double double9 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (short) 0);
        java.math.RoundingMode roundingMode11 = null;
        java.math.BigDecimal bigDecimal12 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 0, roundingMode11);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 0.0d + "'", double7 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal12);
    }

    @Test
    public void test02643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02643");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 1, (short) (byte) 100, (short) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test02644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02644");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int9 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int10 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int11 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 32 + "'", int7 == 32);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 32 + "'", int8 == 32);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 32 + "'", int9 == 32);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 32 + "'", int11 == 32);
    }

    @Test
    public void test02645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02645");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 11.0f, 1, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02646");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 10, (byte) 1, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test02647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02647");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 99L, (double) 32L, (double) 9L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 9.0d + "'", double3 == 9.0d);
    }

    @Test
    public void test02648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02648");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) ' ', (float) 0, (float) (short) 1);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test02649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02649");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-99L), (-101.0d), (double) (short) 0);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-101.0d) + "'", double3 == (-101.0d));
    }

    @Test
    public void test02650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02650");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(35, (int) (short) 100, 52);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02651");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) 1, (long) (short) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02652");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-10.0f), (int) '#', roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02653");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02654");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 1, 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02655");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(1.0d, (double) 97.0f, (double) 52);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
    }

    @Test
    public void test02656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02656");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 2L, (float) 'a', (float) 90L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 97.0f + "'", float3 == 97.0f);
    }

    @Test
    public void test02657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02657");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (byte) 10, 9);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02658");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(0L, 101L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02659");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 99.0f, (-11), roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (int) (short) 100, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02660");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, (int) (short) 100, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02661");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-101.0d), (int) '4', roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02662");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-99.0d), (int) (byte) 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02663");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) 'a', (int) (byte) 10, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test02664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02664");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 100, (byte) 1, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test02665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02665");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 52, (long) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02666");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 1, (float) (-101), (float) 0);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-101.0f) + "'", float3 == (-101.0f));
    }

    @Test
    public void test02667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02667");
        short[] shortArray5 = new short[] { (byte) 0, (byte) 0, (byte) 10, (byte) 10, (byte) 10 };
        short short6 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short7 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        java.lang.Class<?> wildcardClass8 = shortArray5.getClass();
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) 0, (short) 0, (short) 10, (short) 10, (short) 10 });
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) 0 + "'", short6 == (short) 0);
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) 10 + "'", short7 == (short) 10);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test02668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02668");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", (long) (byte) 0);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 0L + "'", long2 == 0L);
    }

    @Test
    public void test02669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02669");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) (short) 1);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 1.0f + "'", float2 == 1.0f);
    }

    @Test
    public void test02670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02670");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(97, 90, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test02671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02671");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (-90), (-100L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02672");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", (int) (short) 0, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02673");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-10.0f), (-1), roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 9, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02674");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) -1, 101, (-99));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 101 + "'", int3 == 101);
    }

    @Test
    public void test02675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02675");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (-9), (long) (-101));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02676");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(35, (-2), (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test02677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02677");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(52.0f, (float) (-100L), (float) (short) 10);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-100.0f) + "'", float3 == (-100.0f));
    }

    @Test
    public void test02678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02678");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (short) 10, 90);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02679");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-99), (double) (-90), (double) 11L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 11.0d + "'", double3 == 11.0d);
    }

    @Test
    public void test02680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02680");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-10L), (float) 'a', 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-10.0f) + "'", float3 == (-10.0f));
    }

    @Test
    public void test02681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02681");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-101L), (float) 35L, (float) (-100L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 35.0f + "'", float3 == 35.0f);
    }

    @Test
    public void test02682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02682");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(0L, 10L, (long) (short) 1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
    }

    @Test
    public void test02683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02683");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(0, (int) (short) -1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02684");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (-2), 2147483647L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02685");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(52.0f, (float) (short) 10, 99.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test02686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02686");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test02687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02687");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 100, 97, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02688");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 10, (short) (byte) 10, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02689");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((-1.0f), (float) 'a', 11.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 97.0f + "'", float3 == 97.0f);
    }

    @Test
    public void test02690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02690");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 90.0f, 1, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (-99), roundingMode5);
        double double7 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        java.math.RoundingMode roundingMode9 = null;
        java.math.BigDecimal bigDecimal10 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (-2), roundingMode9);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 90.0d + "'", double7 == 90.0d);
        org.junit.Assert.assertNotNull(bigDecimal10);
    }

    @Test
    public void test02691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02691");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-2), 2L, (-11L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-11L) + "'", long3 == (-11L));
    }

    @Test
    public void test02692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02692");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (short) -1, (long) 97, (long) (-10));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-10L) + "'", long3 == (-10L));
    }

    @Test
    public void test02693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02693");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (short) 100, 2, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02694");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 11.0f, (double) 97.0f, (-2.147483648E9d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-2.147483648E9d) + "'", double3 == (-2.147483648E9d));
    }

    @Test
    public void test02695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02695");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 11, (float) (-9), (float) (-100));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 11.0f + "'", float3 == 11.0f);
    }

    @Test
    public void test02696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02696");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-101.0f), (-101), roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (byte) 1);
        java.math.RoundingMode roundingMode7 = null;
        java.math.BigDecimal bigDecimal8 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (-9), roundingMode7);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal8);
    }

    @Test
    public void test02697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02697");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 100.0d, (int) (short) 10, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02698");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(35, 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02699");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", 35.0d);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 35.0d + "'", double2 == 35.0d);
    }

    @Test
    public void test02700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02700");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 11.0f, (-10), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02701");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) ' ', (float) 99L, (float) (-9));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 99.0f + "'", float3 == 99.0f);
    }

    @Test
    public void test02702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02702");
        float[] floatArray3 = new float[] { 10L, 100, (short) -1 };
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float5 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float6 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float7 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 10.0f, 100.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + (-1.0f) + "'", float4 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float5 + "' != '" + 100.0f + "'", float5 == 100.0f);
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + (-1.0f) + "'", float6 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float7 + "' != '" + (-1.0f) + "'", float7 == (-1.0f));
    }

    @Test
    public void test02703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02703");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 52, (long) 100, (-2147483648L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test02704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02704");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-90), (int) (short) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test02705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02705");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(0L, 9L, (long) (-101));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 9L + "'", long3 == 9L);
    }

    @Test
    public void test02706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02706");
        double[] doubleArray2 = new double[] { 10L, 100.0f };
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double6 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double7 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double8 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        java.lang.Class<?> wildcardClass9 = doubleArray2.getClass();
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] { 10.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 100.0d + "'", double4 == 100.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 100.0d + "'", double5 == 100.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 100.0d + "'", double6 == 100.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 10.0d + "'", double7 == 10.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 100.0d + "'", double8 == 100.0d);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test02707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02707");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(11, (int) 'a', (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 11 + "'", int3 == 11);
    }

    @Test
    public void test02708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02708");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 9.0f, 100, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02709");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(0.0d, (double) 52.0f, (-100.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
    }

    @Test
    public void test02710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02710");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) (-11L));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-11.0f) + "'", float2 == (-11.0f));
    }

    @Test
    public void test02711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02711");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-11), (int) (byte) -1, 11);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-11) + "'", int3 == (-11));
    }

    @Test
    public void test02712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02712");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 100, (byte) 10, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
    }

    @Test
    public void test02713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02713");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 100, 99, (-90));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02714");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 100, (short) (byte) -1, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02715");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 52.0d, (-100), roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (-1L));
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
    }

    @Test
    public void test02716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02716");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (byte) -1, (long) ' ', (-90L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-90L) + "'", long3 == (-90L));
    }

    @Test
    public void test02717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02717");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 1, (short) 100, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test02718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02718");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", 35, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02719");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((-9.0d), (double) '#', (double) 0L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test02720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02720");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f, (int) 'a', roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 97L);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 1.0d + "'", double5 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02721");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 'a', (long) 99, 0L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 99L + "'", long3 == 99L);
    }

    @Test
    public void test02722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02722");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 10L, (double) (-9L), (double) 35.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 35.0d + "'", double3 == 35.0d);
    }

    @Test
    public void test02723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02723");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(0.0f, (float) 1L, (float) (short) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02724");
        byte[] byteArray4 = new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        byte byte5 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray4);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.min(byteArray4);
        byte byte11 = org.apache.commons.lang3.math.NumberUtils.min(byteArray4);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 1 + "'", byte5 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) -1 + "'", byte6 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 1 + "'", byte7 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 1 + "'", byte8 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) 1 + "'", byte9 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) -1 + "'", byte10 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) -1 + "'", byte11 == (byte) -1);
    }

    @Test
    public void test02725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02725");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", 101.0d);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 101.0d + "'", double2 == 101.0d);
    }

    @Test
    public void test02726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02726");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 1, (short) -1, (short) (byte) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02727");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) 0, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test02728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02728");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 1, (short) (byte) 10, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test02729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02729");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (byte) 1, (-90));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02730");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-9), (double) (short) 0, (double) (-90L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-90.0d) + "'", double3 == (-90.0d));
    }

    @Test
    public void test02731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02731");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-99.0f), (double) (-10.0f), (double) (-100L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-10.0d) + "'", double3 == (-10.0d));
    }

    @Test
    public void test02732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02732");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 1, (short) -1, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02733");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 10, (byte) 10, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test02734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02734");
        long[] longArray6 = new long[] { 2147483647L, '#', (-101), 90, (short) 10, (-2147483648L) };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        java.lang.Class<?> wildcardClass10 = longArray6.getClass();
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new long[] { 2147483647L, 35L, (-101L), 90L, 10L, (-2147483648L) });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-2147483648L) + "'", long7 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-2147483648L) + "'", long8 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 2147483647L + "'", long9 == 2147483647L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test02735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02735");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-2.147483648E9d), 52, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02736");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(52L, (long) (-1), (-1L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
    }

    @Test
    public void test02737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02737");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(2L, (long) (-101));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02738");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 0, (short) 100, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test02739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02739");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((-9.0d), (double) (-1.0f), (double) (byte) 10);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
    }

    @Test
    public void test02740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02740");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 10.0f);
        java.lang.Class<?> wildcardClass2 = bigDecimal1.getClass();
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test02741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02741");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (short) 100, (int) (byte) 10, 11);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02742");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((-2.1474836E9f), (float) (byte) 100, (float) (-11L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-2.1474836E9f) + "'", float3 == (-2.1474836E9f));
    }

    @Test
    public void test02743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02743");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 10, (-1.0f), 9.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test02744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02744");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", 32L);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 32L + "'", long2 == 32L);
    }

    @Test
    public void test02745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02745");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) 2L);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 2.0f + "'", float2 == 2.0f);
    }

    @Test
    public void test02746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02746");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(0, 0, 99);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02747");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 0, 99, 35);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 99 + "'", int3 == 99);
    }

    @Test
    public void test02748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02748");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(10, 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02749");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 52, (-90L), (-101L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52L + "'", long3 == 52L);
    }

    @Test
    public void test02750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02750");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) '#', (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
    }

    @Test
    public void test02751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02751");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, 0, roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test02752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02752");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-99), (-100L), (long) (-11));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-100L) + "'", long3 == (-100L));
    }

    @Test
    public void test02753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02753");
        double[] doubleArray4 = new double[] { 'a', (byte) 1, 97, (short) 0 };
        double double5 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray4);
        java.lang.Class<?> wildcardClass6 = doubleArray4.getClass();
        org.junit.Assert.assertNotNull(doubleArray4);
        org.junit.Assert.assertArrayEquals(doubleArray4, new double[] { 97.0d, 1.0d, 97.0d, 0.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 97.0d + "'", double5 == 97.0d);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test02754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02754");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(100L, (long) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02755");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(101L, 99L, (-2L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 101L + "'", long3 == 101L);
    }

    @Test
    public void test02756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02756");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) 'a', (int) (short) -1, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02757");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 97, (-1L), (long) 99);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
    }

    @Test
    public void test02758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02758");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 2147483647L, (float) (-9), (float) 10);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-9.0f) + "'", float3 == (-9.0f));
    }

    @Test
    public void test02759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02759");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((-101.0f), (float) (byte) 0, (float) (-100));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-101.0f) + "'", float3 == (-101.0f));
    }

    @Test
    public void test02760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02760");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 10, 32, (-2));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-2) + "'", int3 == (-2));
    }

    @Test
    public void test02761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02761");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((-99.0d), (-99.0d), (double) (-2L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-99.0d) + "'", double3 == (-99.0d));
    }

    @Test
    public void test02762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02762");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(0, 52, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test02763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02763");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(99, 99, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02764");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(97.0f, 0.0f, (float) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02765");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", (long) ' ');
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 32L + "'", long2 == 32L);
    }

    @Test
    public void test02766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02766");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 0, (byte) -1, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test02767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02767");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 0, (short) 100, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test02768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02768");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (-101), 52L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02769");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(0L, (long) 99);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02770");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(32.0f, 1.0f, (float) (short) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02771");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 9, 52L, (long) (-11));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-11L) + "'", long3 == (-11L));
    }

    @Test
    public void test02772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02772");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-9L), (long) 'a', (long) 9);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
    }

    @Test
    public void test02773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02773");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-11.0f), (double) (short) 100, (-9.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-11.0d) + "'", double3 == (-11.0d));
    }

    @Test
    public void test02774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02774");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, (int) (short) 100, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, (int) (short) 1, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02775");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 0, (double) 11L, (double) 2.1474836E9f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483648E9d + "'", double3 == 2.147483648E9d);
    }

    @Test
    public void test02776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02776");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 32L, (float) 9L, (float) (byte) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02777");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) -1, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02778");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 32.0d);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) 2.0f);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 32.0d + "'", double3 == 32.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 32.0d + "'", double4 == 32.0d);
    }

    @Test
    public void test02779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02779");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) (byte) -1, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02780");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 90.0f, 1, roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test02781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02781");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(90.0f, (float) (-99L), (float) '4');
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 90.0f + "'", float3 == 90.0f);
    }

    @Test
    public void test02782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02782");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((-2.1474836E9f), (float) 0, (float) (-101));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-2.1474836E9f) + "'", float3 == (-2.1474836E9f));
    }

    @Test
    public void test02783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02783");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((-1.0d), 0.0d, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-1.0d) + "'", double3 == (-1.0d));
    }

    @Test
    public void test02784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02784");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) 35L);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 35.0d + "'", double2 == 35.0d);
    }

    @Test
    public void test02785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02785");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(0, (int) (short) 0, 11);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 11 + "'", int3 == 11);
    }

    @Test
    public void test02786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02786");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", (long) (-99));
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + (-99L) + "'", long2 == (-99L));
    }

    @Test
    public void test02787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02787");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 100, (byte) 1, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test02788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02788");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(0.0f, (float) (-90), 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test02789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02789");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-101.0f), (-101), roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (int) (byte) 0, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02790");
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) 1, (byte) 10, (byte) 10, (byte) 100 };
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        java.lang.Class<?> wildcardClass11 = byteArray5.getClass();
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) 1, (byte) 10, (byte) 10, (byte) 100 });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 0 + "'", byte6 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 0 + "'", byte7 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 0 + "'", byte8 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) 100 + "'", byte9 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) 0 + "'", byte10 == (byte) 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test02791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02791");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 90.0f, (int) (byte) 10, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02792");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-101), (-9.0f), (float) '4');
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-101.0f) + "'", float3 == (-101.0f));
    }

    @Test
    public void test02793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02793");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 1, (short) 1, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test02794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02794");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(0, (-2), 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test02795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02795");
        java.math.BigDecimal bigDecimal0 = null;
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal0, (double) 9L);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 9.0d + "'", double2 == 9.0d);
    }

    @Test
    public void test02796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02796");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(9L, 52L, 99L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 99L + "'", long3 == 99L);
    }

    @Test
    public void test02797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02797");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-11), (int) (byte) 1, (-99));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-99) + "'", int3 == (-99));
    }

    @Test
    public void test02798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02798");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((-101.0f), 0.0f, 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test02799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02799");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) (-101L));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-101.0f) + "'", float2 == (-101.0f));
    }

    @Test
    public void test02800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02800");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) -1, (byte) 0, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test02801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02801");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-99L), 11L, 52L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52L + "'", long3 == 52L);
    }

    @Test
    public void test02802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02802");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) 100, (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 99 + "'", int2 == 99);
    }

    @Test
    public void test02803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02803");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (byte) 1, (long) (-101));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02804");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(0, 32, 32);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test02805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02805");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(0, (-10), 99);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-10) + "'", int3 == (-10));
    }

    @Test
    public void test02806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02806");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-11), 35L, (long) 0);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-11L) + "'", long3 == (-11L));
    }

    @Test
    public void test02807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02807");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 100, 0.0d, (double) 99L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test02808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02808");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) '#', (int) (short) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02809");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 35L, (float) (byte) 10, 1.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 35.0f + "'", float3 == 35.0f);
    }

    @Test
    public void test02810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02810");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(90L, (-99L), (-1L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 90L + "'", long3 == 90L);
    }

    @Test
    public void test02811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02811");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) '#', (float) (-9), (float) (byte) -1);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-9.0f) + "'", float3 == (-9.0f));
    }

    @Test
    public void test02812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02812");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-11.0f), (-9), roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test02813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02813");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d, (-2), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02814");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, (int) (short) 100, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, 90, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02815");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int9 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 32 + "'", int8 == 32);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
    }

    @Test
    public void test02816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02816");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 11, (long) (-9));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02817");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) -1, (-9), 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02818");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(52L, (long) 1, (long) (-100));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-100L) + "'", long3 == (-100L));
    }

    @Test
    public void test02819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02819");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02820");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) 2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5);
        double double7 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal5);
        java.math.RoundingMode roundingMode9 = null;
        java.math.BigDecimal bigDecimal10 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5, 90, roundingMode9);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 1.0d + "'", double4 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal5);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 1.0d + "'", double7 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal10);
    }

    @Test
    public void test02821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02821");
        long[] longArray6 = new long[] { 2147483647L, '#', (-101), 90, (short) 10, (-2147483648L) };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long10 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long11 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long12 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long13 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        java.lang.Class<?> wildcardClass14 = longArray6.getClass();
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new long[] { 2147483647L, 35L, (-101L), 90L, 10L, (-2147483648L) });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-2147483648L) + "'", long7 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-2147483648L) + "'", long8 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 2147483647L + "'", long9 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + (-2147483648L) + "'", long10 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + (-2147483648L) + "'", long11 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 2147483647L + "'", long12 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + (-2147483648L) + "'", long13 == (-2147483648L));
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test02822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02822");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(0, (int) (byte) 1, (-11));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02823");
        short[] shortArray5 = new short[] { (short) 10, (short) 0, (byte) 0, (byte) 1, (short) 0 };
        short short6 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short7 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short8 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short9 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short10 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short11 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short12 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short13 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short14 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short15 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) 10, (short) 0, (short) 0, (short) 1, (short) 0 });
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) 0 + "'", short6 == (short) 0);
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) 0 + "'", short7 == (short) 0);
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) 10 + "'", short8 == (short) 10);
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) 10 + "'", short9 == (short) 10);
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) 0 + "'", short10 == (short) 0);
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) 10 + "'", short11 == (short) 10);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 0 + "'", short12 == (short) 0);
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) 10 + "'", short13 == (short) 10);
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 10 + "'", short14 == (short) 10);
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) 10 + "'", short15 == (short) 10);
    }

    @Test
    public void test02824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02824");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 35, (double) 0, (double) (-2.1474836E9f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-2.147483648E9d) + "'", double3 == (-2.147483648E9d));
    }

    @Test
    public void test02825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02825");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(32, (-2), (-99));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-99) + "'", int3 == (-99));
    }

    @Test
    public void test02826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02826");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(0.0f, 32.0f, (float) (byte) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02827");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (short) 100, (float) 0, (-99.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02828");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-9), (double) 2, (double) (-1L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test02829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02829");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("hi!", 9, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: Character h is neither a decimal digit number, decimal point, nor \"e\" notation exponential mark.");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02830");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-101L), (long) (-101));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test02831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02831");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(0.0f, 97.0f, (float) 52L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test02832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02832");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 11, (float) 2L, (float) 99L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 99.0f + "'", float3 == 99.0f);
    }

    @Test
    public void test02833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02833");
        float[] floatArray3 = new float[] { 10L, 100, (short) -1 };
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float5 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float6 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float7 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float8 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float9 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float10 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float11 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float12 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float13 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 10.0f, 100.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + (-1.0f) + "'", float4 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float5 + "' != '" + 100.0f + "'", float5 == 100.0f);
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + 100.0f + "'", float6 == 100.0f);
        org.junit.Assert.assertTrue("'" + float7 + "' != '" + 100.0f + "'", float7 == 100.0f);
        org.junit.Assert.assertTrue("'" + float8 + "' != '" + (-1.0f) + "'", float8 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float9 + "' != '" + 100.0f + "'", float9 == 100.0f);
        org.junit.Assert.assertTrue("'" + float10 + "' != '" + 100.0f + "'", float10 == 100.0f);
        org.junit.Assert.assertTrue("'" + float11 + "' != '" + 100.0f + "'", float11 == 100.0f);
        org.junit.Assert.assertTrue("'" + float12 + "' != '" + 100.0f + "'", float12 == 100.0f);
        org.junit.Assert.assertTrue("'" + float13 + "' != '" + 100.0f + "'", float13 == 100.0f);
    }

    @Test
    public void test02834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02834");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (byte) 100, (long) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02835");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 52, 1L, (long) 90);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test02836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02836");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 100, (short) 10, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test02837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02837");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 52, (float) (-10), 9.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-10.0f) + "'", float3 == (-10.0f));
    }

    @Test
    public void test02838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02838");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 10, (long) (-10), (long) (byte) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
    }

    @Test
    public void test02839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02839");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) '4', 0L, 9L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52L + "'", long3 == 52L);
    }

    @Test
    public void test02840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02840");
        long[] longArray6 = new long[] { 2147483647L, '#', (-101), 90, (short) 10, (-2147483648L) };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long10 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long11 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long12 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long13 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long14 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long15 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long16 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long17 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long18 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long19 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long20 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long21 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new long[] { 2147483647L, 35L, (-101L), 90L, 10L, (-2147483648L) });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-2147483648L) + "'", long7 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-2147483648L) + "'", long8 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 2147483647L + "'", long9 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + (-2147483648L) + "'", long10 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 2147483647L + "'", long11 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 2147483647L + "'", long12 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 2147483647L + "'", long13 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 2147483647L + "'", long14 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + (-2147483648L) + "'", long15 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + (-2147483648L) + "'", long16 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 2147483647L + "'", long17 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 2147483647L + "'", long18 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long19 + "' != '" + 2147483647L + "'", long19 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long20 + "' != '" + (-2147483648L) + "'", long20 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long21 + "' != '" + (-2147483648L) + "'", long21 == (-2147483648L));
    }

    @Test
    public void test02841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02841");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-10), 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02842");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-10L), 0L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02843");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-9.0d), 2, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (-99.0d));
        java.lang.Class<?> wildcardClass6 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-9.0d) + "'", double5 == (-9.0d));
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test02844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02844");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 1, (short) 0, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test02845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02845");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(32L, (long) 2);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02846");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) -1, (short) 1, (short) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02847");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-101), (float) 100L, (-99.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test02848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02848");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(2, 0, 97);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02849");
        int[] intArray2 = new int[] { (byte) 10, 90 };
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int4 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int7 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int8 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int9 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int10 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] { 10, 90 });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 90 + "'", int4 == 90);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 90 + "'", int7 == 90);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 90 + "'", int8 == 90);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 90 + "'", int10 == 90);
    }

    @Test
    public void test02850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02850");
        java.math.BigDecimal bigDecimal0 = null;
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal0, 100, roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test02851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02851");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 2.0f, (int) '#', roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test02852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02852");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", (long) ' ');
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 32L + "'", long2 == 32L);
    }

    @Test
    public void test02853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02853");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (short) 1, 101);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02854");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-2), (float) 97, (-100.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 97.0f + "'", float3 == 97.0f);
    }

    @Test
    public void test02855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02855");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) 2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal4);
        org.junit.Assert.assertNotNull(bigDecimal5);
    }

    @Test
    public void test02856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02856");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(10.0f, (float) 101, (float) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test02857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02857");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 100, 11.0f, (float) 2);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.0f + "'", float3 == 2.0f);
    }

    @Test
    public void test02858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02858");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 1, (short) 0, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test02859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02859");
        double[] doubleArray2 = new double[] { 10L, 100.0f };
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double6 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double7 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double8 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double9 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] { 10.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 100.0d + "'", double4 == 100.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 10.0d + "'", double5 == 10.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 10.0d + "'", double7 == 10.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 100.0d + "'", double8 == 100.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 100.0d + "'", double9 == 100.0d);
    }

    @Test
    public void test02860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02860");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 10, (byte) -1, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
    }

    @Test
    public void test02861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02861");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 10, (short) (byte) -1, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test02862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02862");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 1, (short) 100, (short) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test02863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02863");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 99.0d, 97, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 0, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02864");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((-2147483648L), (long) 97, (long) 35);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-2147483648L) + "'", long3 == (-2147483648L));
    }

    @Test
    public void test02865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02865");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) '4', (long) 90, 0L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 90L + "'", long3 == 90L);
    }

    @Test
    public void test02866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02866");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-11), 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-11) + "'", int3 == (-11));
    }

    @Test
    public void test02867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02867");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(97.0d, (double) 97.0f, (double) 100L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
    }

    @Test
    public void test02868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02868");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (short) -1, 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02869");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(9, 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02870");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 0, (short) (byte) 1, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02871");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (-90), (long) (byte) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02872");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("hi!", (-90));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-90) + "'", int2 == (-90));
    }

    @Test
    public void test02873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02873");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (-100.0f));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-100.0f) + "'", float2 == (-100.0f));
    }

    @Test
    public void test02874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02874");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) 0, 0L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test02875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02875");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 35L, (float) 99, (float) 1L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 99.0f + "'", float3 == 99.0f);
    }

    @Test
    public void test02876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02876");
        double[] doubleArray3 = new double[] { '#', 32.0d, 90 };
        double double4 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double5 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double7 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double8 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double9 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        java.lang.Class<?> wildcardClass10 = doubleArray3.getClass();
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 35.0d, 32.0d, 90.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 32.0d + "'", double4 == 32.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 32.0d + "'", double5 == 32.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 32.0d + "'", double6 == 32.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 32.0d + "'", double7 == 32.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 90.0d + "'", double8 == 90.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 90.0d + "'", double9 == 90.0d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test02877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02877");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max(1.0d, (double) (-101.0f), (-99.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
    }

    @Test
    public void test02878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02878");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) 35L);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 35.0f + "'", float2 == 35.0f);
    }

    @Test
    public void test02879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02879");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((-100.0d), (-100.0d), (double) (-101L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
    }

    @Test
    public void test02880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02880");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 1, (byte) 1, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test02881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02881");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", (-2147483648L));
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + (-2147483648L) + "'", long2 == (-2147483648L));
    }

    @Test
    public void test02882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02882");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 0, (float) 35L, 1.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test02883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02883");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 0.0f, (double) (short) -1, (double) (-9));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test02884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02884");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (short) -1, 100, (-2));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-2) + "'", int3 == (-2));
    }

    @Test
    public void test02885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02885");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (short) 100, (-100), 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02886");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(2L, (long) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02887");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 0, (short) 10, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test02888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02888");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(1, (int) (short) -1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02889");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(35, 90);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02890");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f);
        java.math.RoundingMode roundingMode3 = null;
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, (-2), roundingMode3);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test02891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02891");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", 32L);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 32L + "'", long2 == 32L);
    }

    @Test
    public void test02892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02892");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-99L), (long) (-101));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02893");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 10, (float) '4', (float) (-1L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test02894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02894");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-100L), (float) 0, (float) (-90));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test02895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02895");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 1, 100, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test02896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02896");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-1), (-10));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02897");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-100.0f), (-99), roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test02898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02898");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-10.0f), (double) 52L, (double) (-2L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 52.0d + "'", double3 == 52.0d);
    }

    @Test
    public void test02899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02899");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-11.0d), 0, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + (-11.0d) + "'", double4 == (-11.0d));
    }

    @Test
    public void test02900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02900");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) -1, (long) 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02901");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) -1, (byte) 0, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
    }

    @Test
    public void test02902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02902");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 10.0d, (int) (short) 100, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02903");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.147483648E9d, 0, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, 1.0d);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 2.147483648E9d + "'", double5 == 2.147483648E9d);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02904");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-100), (double) (-100L), 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
    }

    @Test
    public void test02905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02905");
        int[] intArray2 = new int[] { (byte) 10, 90 };
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int4 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int5 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int6 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int7 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        java.lang.Class<?> wildcardClass8 = intArray2.getClass();
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] { 10, 90 });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 90 + "'", int4 == 90);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 90 + "'", int5 == 90);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 90 + "'", int6 == 90);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 90 + "'", int7 == 90);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test02906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02906");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 10, (short) 100, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test02907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02907");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 99, (double) 97, (double) (-1.0f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 99.0d + "'", double3 == 99.0d);
    }

    @Test
    public void test02908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02908");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 2, (long) 2, (long) 52);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52L + "'", long3 == 52L);
    }

    @Test
    public void test02909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02909");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (byte) -1, (-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test02910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02910");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((-11L), (long) '4', (long) (byte) 100);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-11L) + "'", long3 == (-11L));
    }

    @Test
    public void test02911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02911");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 90.0f, 1, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (-99), roundingMode5);
        java.math.BigDecimal bigDecimal7 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal6);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertNotNull(bigDecimal7);
    }

    @Test
    public void test02912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02912");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-90L), 99L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02913");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (-99.0d));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-99.0d) + "'", double2 == (-99.0d));
    }

    @Test
    public void test02914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02914");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 52.0f, 10, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test02915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02915");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 0.0f, (double) (-10L), (-1.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test02916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02916");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 32, (long) (byte) -1, (long) (short) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
    }

    @Test
    public void test02917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02917");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 1, (short) 10, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test02918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02918");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", (long) (-10));
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + (-10L) + "'", long2 == (-10L));
    }

    @Test
    public void test02919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02919");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 9, (float) 100L, (float) (byte) 0);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test02920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02920");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(2, 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02921");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) -1, (byte) -1, (byte) -1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test02922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02922");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(99L, 2147483647L, (-100L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 2147483647L + "'", long3 == 2147483647L);
    }

    @Test
    public void test02923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02923");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 0, (int) (short) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02924");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(1, 32, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02925");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 100.0f, (int) 'a', roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 35, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02926");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) 100L);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 100.0f + "'", float2 == 100.0f);
    }

    @Test
    public void test02927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02927");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-1), 101.0d, (double) (-101.0f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-101.0d) + "'", double3 == (-101.0d));
    }

    @Test
    public void test02928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02928");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 0.0d, 101, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 101, roundingMode5);
        double double7 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal6);
        double double8 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal6);
        java.math.RoundingMode roundingMode10 = null;
        java.math.BigDecimal bigDecimal11 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal6, 10, roundingMode10);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 0.0d + "'", double7 == 0.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 0.0d + "'", double8 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal11);
    }

    @Test
    public void test02929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02929");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (short) 10, 10, 52);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test02930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02930");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) '4', 1, 9);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02931");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 0, (long) (short) 1, 97L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
    }

    @Test
    public void test02932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02932");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) 9L);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 9.0d + "'", double2 == 9.0d);
    }

    @Test
    public void test02933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02933");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 52, (-10.0f), (-101.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 52.0f + "'", float3 == 52.0f);
    }

    @Test
    public void test02934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02934");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (byte) 1, (long) (-10), (long) (-10));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test02935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02935");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) '4', 0L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02936");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(100L, (-99L), 97L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test02937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02937");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 1, (byte) 0, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test02938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02938");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(11.0d, (double) '4', (-99.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-99.0d) + "'", double3 == (-99.0d));
    }

    @Test
    public void test02939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02939");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, (int) (byte) 1, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (-1), roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02940");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-100), (double) (-99L), (double) 101.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 101.0d + "'", double3 == 101.0d);
    }

    @Test
    public void test02941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02941");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(52.0f, (float) (-1), (float) 99);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test02942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02942");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 101, 0.0f, (float) 9L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test02943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02943");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-2), 9);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02944");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 10, (byte) 0, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test02945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02945");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-11), (-2), (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-11) + "'", int3 == (-11));
    }

    @Test
    public void test02946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02946");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-11), (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02947");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-11.0d), 2, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + (-11.0d) + "'", double4 == (-11.0d));
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-11.0d) + "'", double5 == (-11.0d));
    }

    @Test
    public void test02948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02948");
        double[] doubleArray2 = new double[] { 10L, 100.0f };
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double6 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double7 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        java.lang.Class<?> wildcardClass8 = doubleArray2.getClass();
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] { 10.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 100.0d + "'", double4 == 100.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 10.0d + "'", double5 == 10.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 100.0d + "'", double7 == 100.0d);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test02949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02949");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (byte) 100, (double) 9L, (double) 10);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 100.0d + "'", double3 == 100.0d);
    }

    @Test
    public void test02950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02950");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 9L, (float) (-1), 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 9.0f + "'", float3 == 9.0f);
    }

    @Test
    public void test02951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02951");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 100, (short) 10, (short) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test02952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02952");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(9, 101);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02953");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) 101L);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 101.0f + "'", float2 == 101.0f);
    }

    @Test
    public void test02954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02954");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(1L, (long) (-100), (long) (byte) 100);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test02955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02955");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) -1, (byte) 10, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test02956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02956");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(0L, (long) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02957");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) ' ', (long) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02958");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 0, (short) 1, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test02959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02959");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 100, (short) (byte) 100, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test02960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02960");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max(0.0d, (double) 9, (double) (-2));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 9.0d + "'", double3 == 9.0d);
    }

    @Test
    public void test02961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02961");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 101L, (double) 0, 2.0E9d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.0E9d + "'", double3 == 2.0E9d);
    }

    @Test
    public void test02962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02962");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (-100), 10L, (long) 100);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test02963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02963");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-90), 0.0d, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-90.0d) + "'", double3 == (-90.0d));
    }

    @Test
    public void test02964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02964");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(11, 99, (-10));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-10) + "'", int3 == (-10));
    }

    @Test
    public void test02965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02965");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(52, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02966");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 97, 52L, (long) (byte) 10);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
    }

    @Test
    public void test02967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02967");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 32, (float) 101L, (float) 52);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 101.0f + "'", float3 == 101.0f);
    }

    @Test
    public void test02968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02968");
        java.math.BigDecimal bigDecimal0 = null;
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal0, (double) 90.0f);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 90.0d + "'", double2 == 90.0d);
    }

    @Test
    public void test02969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02969");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 97.0f, (double) 99.0f, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test02970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02970");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (short) -1, (float) 1L, (float) 101);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 101.0f + "'", float3 == 101.0f);
    }

    @Test
    public void test02971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02971");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 101, 0L, (long) 0);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
    }

    @Test
    public void test02972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02972");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 52L, 0.0d, (double) '#');
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 52.0d + "'", double3 == 52.0d);
    }

    @Test
    public void test02973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02973");
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) 1, (byte) 10, (byte) 10, (byte) 100 };
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte11 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) 1, (byte) 10, (byte) 10, (byte) 100 });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 0 + "'", byte6 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 100 + "'", byte7 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 0 + "'", byte8 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) 100 + "'", byte9 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) 0 + "'", byte10 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 100 + "'", byte11 == (byte) 100);
    }

    @Test
    public void test02974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02974");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-99.0d));
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.lang.Class<?> wildcardClass3 = bigDecimal2.getClass();
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test02975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02975");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-99.0d));
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.lang.Class<?> wildcardClass4 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test02976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02976");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-1L), (long) (short) 100, (long) (-2));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test02977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02977");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 10L, (-101.0f), (float) 32);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 32.0f + "'", float3 == 32.0f);
    }

    @Test
    public void test02978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02978");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-101), (float) (-11), (-2.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-101.0f) + "'", float3 == (-101.0f));
    }

    @Test
    public void test02979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02979");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-99.0f), (int) (byte) 10, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 99, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test02980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02980");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (short) -1, (double) 1, (double) 1L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
    }

    @Test
    public void test02981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02981");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(0, 90, 97);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test02982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02982");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 100, (short) (byte) 100, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test02983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02983");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-90), (float) (byte) -1, (float) (-99L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test02984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02984");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) 100, (-99L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02985");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-11), 2.1474836E9f, (float) (byte) 10);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-11.0f) + "'", float3 == (-11.0f));
    }

    @Test
    public void test02986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02986");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-11.0d), 99, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, 35.0d);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-11.0d) + "'", double5 == (-11.0d));
    }

    @Test
    public void test02987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02987");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 101L, (double) (-99.0f), (double) 9L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 101.0d + "'", double3 == 101.0d);
    }

    @Test
    public void test02988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02988");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(52, 0, 101);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02989");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) 10, (long) 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test02990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02990");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-1L), 1.0f, (float) 99L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test02991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02991");
        double[] doubleArray2 = new double[] { 10L, 100.0f };
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double6 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double7 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double8 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double9 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double10 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double11 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        java.lang.Class<?> wildcardClass12 = doubleArray2.getClass();
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] { 10.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 100.0d + "'", double4 == 100.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 10.0d + "'", double5 == 10.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 100.0d + "'", double6 == 100.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 10.0d + "'", double7 == 10.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 100.0d + "'", double8 == 100.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 10.0d + "'", double9 == 10.0d);
        org.junit.Assert.assertTrue("'" + double10 + "' != '" + 100.0d + "'", double10 == 100.0d);
        org.junit.Assert.assertTrue("'" + double11 + "' != '" + 100.0d + "'", double11 == 100.0d);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test02992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02992");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (short) -1, 0L, (long) (short) 100);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test02993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02993");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) ' ', 0, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test02994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02994");
        long[] longArray6 = new long[] { (-99L), '4', (byte) 10, (short) -1, ' ', ' ' };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        java.lang.Class<?> wildcardClass8 = longArray6.getClass();
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new long[] { (-99L), 52L, 10L, (-1L), 32L, 32L });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-99L) + "'", long7 == (-99L));
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test02995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02995");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) 1, (long) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test02996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02996");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 2.1474836E9f, 0, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, 2.147483648E9d);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 2.147483648E9d + "'", double5 == 2.147483648E9d);
    }

    @Test
    public void test02997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02997");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 32, 0.0f, 2.1474836E9f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.1474836E9f + "'", float3 == 2.1474836E9f);
    }

    @Test
    public void test02998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02998");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-101L), (double) (-99.0f), (double) (-100.0f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-101.0d) + "'", double3 == (-101.0d));
    }

    @Test
    public void test02999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test02999");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 100, (double) (short) 0, (-2.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-2.0d) + "'", double3 == (-2.0d));
    }

    @Test
    public void test03000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest5.test03000");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((short) (byte) 10, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 9 + "'", int2 == 9);
    }
}

