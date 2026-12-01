package org.apache.commons.lang3.math;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class NumberUtilsRandoopTest8 {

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
    public void test04001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04001");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-10L), (float) 2147483647L, (-9.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-10.0f) + "'", float3 == (-10.0f));
    }

    @Test
    public void test04002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04002");
        int int2 = org.apache.commons.lang3.math.NumberUtils.toInt("hi!", 101);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 101 + "'", int2 == 101);
    }

    @Test
    public void test04003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04003");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 10, (short) 100, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test04004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04004");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((-101.0d), (double) (-101L), (double) (-100L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-101.0d) + "'", double3 == (-101.0d));
    }

    @Test
    public void test04005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04005");
        double[] doubleArray3 = new double[] { '#', 32.0d, 90 };
        double double4 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double5 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double7 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double8 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double9 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double10 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 35.0d, 32.0d, 90.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 32.0d + "'", double4 == 32.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 32.0d + "'", double5 == 32.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 32.0d + "'", double6 == 32.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 32.0d + "'", double7 == 32.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 90.0d + "'", double8 == 90.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 90.0d + "'", double9 == 90.0d);
        org.junit.Assert.assertTrue("'" + double10 + "' != '" + 32.0d + "'", double10 == 32.0d);
    }

    @Test
    public void test04006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04006");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(11L, 35L, (-101L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
    }

    @Test
    public void test04007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04007");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) -1, 1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test04008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04008");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-11), (double) 32, (double) 2.1474836E9f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483648E9d + "'", double3 == 2.147483648E9d);
    }

    @Test
    public void test04009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04009");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) (byte) 10, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04010");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.147483647E9d, (int) (short) 10, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04011");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (byte) 10, (long) 2, (long) (-10));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
    }

    @Test
    public void test04012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04012");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 1, (short) -1, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04013");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((-101.0d), (double) 11L, (double) (short) 10);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-101.0d) + "'", double3 == (-101.0d));
    }

    @Test
    public void test04014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04014");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 10, (float) (-1), (-101.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test04015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04015");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 100.0f, (int) (byte) 1, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04016");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((-100.0f), (float) 11L, (float) 32);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 32.0f + "'", float3 == 32.0f);
    }

    @Test
    public void test04017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04017");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (short) 10, (int) (short) 0, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04018");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 10, (-11), 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test04019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04019");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-100.0d));
        java.lang.Class<?> wildcardClass2 = bigDecimal1.getClass();
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test04020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04020");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-1L), (double) (-1), (double) '4');
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-1.0d) + "'", double3 == (-1.0d));
    }

    @Test
    public void test04021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04021");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 90L, (double) (-11L), (double) 0L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 90.0d + "'", double3 == 90.0d);
    }

    @Test
    public void test04022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04022");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (byte) 1, (long) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04023");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 35.0f, (double) (-11L), (double) 99.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 99.0d + "'", double3 == 99.0d);
    }

    @Test
    public void test04024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04024");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-2), 0, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04025");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (byte) 0, (float) (-10), (float) 2L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.0f + "'", float3 == 2.0f);
    }

    @Test
    public void test04026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04026");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-9), (-100), (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-100) + "'", int3 == (-100));
    }

    @Test
    public void test04027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04027");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 'a', (long) 99);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04028");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-1.0f), (double) 2147483647L, (double) 100L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-1.0d) + "'", double3 == (-1.0d));
    }

    @Test
    public void test04029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04029");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) -1, (byte) -1, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test04030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04030");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 1, 2.0f, (float) (short) -1);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test04031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04031");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-10L), (-11.0d), (double) (-11));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-10.0d) + "'", double3 == (-10.0d));
    }

    @Test
    public void test04032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04032");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-2.147483648E9d), 97, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04033");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 32.0d, (-100), roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (-2L));
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test04034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04034");
        double[] doubleArray3 = new double[] { '#', 32.0d, 90 };
        double double4 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double5 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double7 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double8 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double9 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double10 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double11 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double12 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 35.0d, 32.0d, 90.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 32.0d + "'", double4 == 32.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 90.0d + "'", double5 == 90.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 90.0d + "'", double6 == 90.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 90.0d + "'", double7 == 90.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 32.0d + "'", double8 == 32.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 32.0d + "'", double9 == 32.0d);
        org.junit.Assert.assertTrue("'" + double10 + "' != '" + 90.0d + "'", double10 == 90.0d);
        org.junit.Assert.assertTrue("'" + double11 + "' != '" + 32.0d + "'", double11 == 32.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 32.0d + "'", double12 == 32.0d);
    }

    @Test
    public void test04035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04035");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) -1, (short) (byte) -1, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04036");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(2L, (long) 32, (long) (-11));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-11L) + "'", long3 == (-11L));
    }

    @Test
    public void test04037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04037");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(11, 97, (-2));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test04038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04038");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 9, (float) 52, (-10.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-10.0f) + "'", float3 == (-10.0f));
    }

    @Test
    public void test04039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04039");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-100.0f));
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) (-1));
        java.lang.Class<?> wildcardClass6 = bigDecimal1.getClass();
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-100.0d) + "'", double2 == (-100.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-100.0d) + "'", double5 == (-100.0d));
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test04040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04040");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d, 52, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 97.0d + "'", double4 == 97.0d);
    }

    @Test
    public void test04041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04041");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 2147483647L, (double) 90.0f, (double) (short) 10);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483647E9d + "'", double3 == 2.147483647E9d);
    }

    @Test
    public void test04042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04042");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 10, (-1), 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04043");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 100, (short) 100, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test04044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04044");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 1.0d, (int) 'a', roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04045");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-100L), (float) (-101L), (float) (-10));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-101.0f) + "'", float3 == (-101.0f));
    }

    @Test
    public void test04046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04046");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f, (-100), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04047");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-1), (-1), (-100));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-100) + "'", int3 == (-100));
    }

    @Test
    public void test04048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04048");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-11L), (float) (-100L), (-2.1474836E9f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-11.0f) + "'", float3 == (-11.0f));
    }

    @Test
    public void test04049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04049");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(0, (-99), 9);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 9 + "'", int3 == 9);
    }

    @Test
    public void test04050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04050");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-100.0f));
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) (-90.0f));
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + (-100.0d) + "'", double4 == (-100.0d));
    }

    @Test
    public void test04051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04051");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(0L, (long) (short) 10, 32L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
    }

    @Test
    public void test04052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04052");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(101, 101, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 101 + "'", int3 == 101);
    }

    @Test
    public void test04053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04053");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (-99), (long) 1, (long) (-9));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test04054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04054");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(97.0d, 0.0d, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test04055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04055");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 101L, (double) (-2), (double) 2.1474836E9f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483648E9d + "'", double3 == 2.147483648E9d);
    }

    @Test
    public void test04056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04056");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (byte) 10, 99.0d, (double) 11);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
    }

    @Test
    public void test04057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04057");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d, (-9), roundingMode2);
        java.lang.Class<?> wildcardClass4 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test04058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04058");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.0d, (int) (short) 1, roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test04059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04059");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 90.0d, 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04060");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((-90.0f), (float) 90L, (float) 90L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-90.0f) + "'", float3 == (-90.0f));
    }

    @Test
    public void test04061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04061");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 52, (float) 10, (float) 2L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.0f + "'", float3 == 2.0f);
    }

    @Test
    public void test04062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04062");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 10, 10, 32);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test04063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04063");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 101.0d, 100, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04064");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 90.0d, (int) 'a', roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (int) (byte) 1, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test04065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04065");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(10L, (-10L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04066");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 100, (byte) 100, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test04067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04067");
        double[] doubleArray2 = new double[] { 10L, 100.0f };
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double6 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double7 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double8 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double9 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double10 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        double double11 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray2);
        double double12 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray2);
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] { 10.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 100.0d + "'", double4 == 100.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 10.0d + "'", double5 == 10.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 100.0d + "'", double7 == 100.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 100.0d + "'", double8 == 100.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 10.0d + "'", double9 == 10.0d);
        org.junit.Assert.assertTrue("'" + double10 + "' != '" + 10.0d + "'", double10 == 10.0d);
        org.junit.Assert.assertTrue("'" + double11 + "' != '" + 100.0d + "'", double11 == 100.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 10.0d + "'", double12 == 10.0d);
    }

    @Test
    public void test04068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04068");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 101, 35.0f, (float) 'a');
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 101.0f + "'", float3 == 101.0f);
    }

    @Test
    public void test04069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04069");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 0, (long) 97, (long) (byte) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
    }

    @Test
    public void test04070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04070");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((-90L), (long) (-9), (long) (-9));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-90L) + "'", long3 == (-90L));
    }

    @Test
    public void test04071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04071");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) 35);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 35.0f + "'", float2 == 35.0f);
    }

    @Test
    public void test04072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04072");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 1, (short) (byte) -1, (short) (byte) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test04073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04073");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-11), (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04074");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", 9.0f);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 9.0f + "'", float2 == 9.0f);
    }

    @Test
    public void test04075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04075");
        short[] shortArray2 = new short[] { (byte) -1, (byte) 0 };
        short short3 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short4 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short5 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short6 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short7 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short8 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short9 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short10 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short11 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short12 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short13 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] { (short) -1, (short) 0 });
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
        org.junit.Assert.assertTrue("'" + short4 + "' != '" + (short) -1 + "'", short4 == (short) -1);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) -1 + "'", short5 == (short) -1);
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) -1 + "'", short7 == (short) -1);
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) -1 + "'", short8 == (short) -1);
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) -1 + "'", short9 == (short) -1);
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) -1 + "'", short10 == (short) -1);
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) 0 + "'", short11 == (short) 0);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 0 + "'", short12 == (short) 0);
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) -1 + "'", short13 == (short) -1);
    }

    @Test
    public void test04076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04076");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 99, (-2L), (-2147483648L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 99L + "'", long3 == 99L);
    }

    @Test
    public void test04077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04077");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(101, 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04078");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(90, (-90));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04079");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(90, (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04080");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-101), (float) (-2147483648L), (float) 100);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-2.1474836E9f) + "'", float3 == (-2.1474836E9f));
    }

    @Test
    public void test04081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04081");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 0, (short) (byte) 1, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test04082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04082");
        short[] shortArray5 = new short[] { (short) 10, (short) 0, (byte) 0, (byte) 1, (short) 0 };
        short short6 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short7 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short8 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short9 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short10 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short11 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short12 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short13 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short14 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short15 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short16 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) 10, (short) 0, (short) 0, (short) 1, (short) 0 });
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) 0 + "'", short6 == (short) 0);
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) 0 + "'", short7 == (short) 0);
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) 10 + "'", short8 == (short) 10);
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) 10 + "'", short9 == (short) 10);
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) 0 + "'", short10 == (short) 0);
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) 0 + "'", short11 == (short) 0);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 10 + "'", short12 == (short) 10);
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) 10 + "'", short13 == (short) 10);
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 0 + "'", short14 == (short) 0);
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) 0 + "'", short15 == (short) 0);
        org.junit.Assert.assertTrue("'" + short16 + "' != '" + (short) 0 + "'", short16 == (short) 0);
    }

    @Test
    public void test04083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04083");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 1L, (float) (-11L), (float) (-99));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-99.0f) + "'", float3 == (-99.0f));
    }

    @Test
    public void test04084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04084");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max(2.0E9d, (double) (-2.1474836E9f), (double) (byte) 10);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.0E9d + "'", double3 == 2.0E9d);
    }

    @Test
    public void test04085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04085");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(0L, 9L, (-2147483648L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-2147483648L) + "'", long3 == (-2147483648L));
    }

    @Test
    public void test04086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04086");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-1), 0.0f, (-100.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test04087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04087");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) 'a', 0, 35);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04088");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-10.0f), 101.0d, (double) 35.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-10.0d) + "'", double3 == (-10.0d));
    }

    @Test
    public void test04089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04089");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 1, (short) 10, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test04090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04090");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 9, (double) 11L, (double) (short) 1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 11.0d + "'", double3 == 11.0d);
    }

    @Test
    public void test04091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04091");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 10, (short) 100, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test04092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04092");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 1, (short) -1, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test04093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04093");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) 0, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04094");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, (-9), roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, 97.0d);
        java.math.RoundingMode roundingMode7 = null;
        java.math.BigDecimal bigDecimal8 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (int) '4', roundingMode7);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal8);
    }

    @Test
    public void test04095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04095");
        long[] longArray4 = new long[] { (short) 1, (byte) 10, (byte) -1, (byte) 10 };
        long long5 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long6 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long7 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        long long10 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long11 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        long long12 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long13 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long14 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long15 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, (-1L), 10L });
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10L + "'", long7 == 10L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10L + "'", long9 == 10L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + (-1L) + "'", long10 == (-1L));
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10L + "'", long11 == 10L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + (-1L) + "'", long12 == (-1L));
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + (-1L) + "'", long13 == (-1L));
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + (-1L) + "'", long14 == (-1L));
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + (-1L) + "'", long15 == (-1L));
    }

    @Test
    public void test04096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04096");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(10L, 0L, 90L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 90L + "'", long3 == 90L);
    }

    @Test
    public void test04097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04097");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-100.0f));
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal2);
        java.lang.Class<?> wildcardClass4 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test04098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04098");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (-2.0f));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-2.0f) + "'", float2 == (-2.0f));
    }

    @Test
    public void test04099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04099");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) ' ', (-9), (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test04100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04100");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 0, (byte) 0, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test04101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04101");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-10L), (long) (-1), 35L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
    }

    @Test
    public void test04102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04102");
        byte[] byteArray2 = new byte[] { (byte) 10, (byte) -1 };
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max(byteArray2);
        byte byte4 = org.apache.commons.lang3.math.NumberUtils.min(byteArray2);
        byte byte5 = org.apache.commons.lang3.math.NumberUtils.max(byteArray2);
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray2);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.max(byteArray2);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.min(byteArray2);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10, (byte) -1 });
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte4 + "' != '" + (byte) -1 + "'", byte4 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 10 + "'", byte5 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) -1 + "'", byte6 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 10 + "'", byte7 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) -1 + "'", byte8 == (byte) -1);
    }

    @Test
    public void test04103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04103");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 0, (short) (byte) 10, (short) (byte) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test04104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04104");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 99.0d, 9, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 99.0d + "'", double4 == 99.0d);
    }

    @Test
    public void test04105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04105");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 1, 52, (-90));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-90) + "'", int3 == (-90));
    }

    @Test
    public void test04106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04106");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 1, 90, (-10));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-10) + "'", int3 == (-10));
    }

    @Test
    public void test04107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04107");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 10, (float) 2L, (float) (-2L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-2.0f) + "'", float3 == (-2.0f));
    }

    @Test
    public void test04108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04108");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-100), (-99), (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test04109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04109");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 10.0f);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, 0.0d);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, (-9), roundingMode5);
        double double8 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal6, (-1.0d));
        java.math.BigDecimal bigDecimal9 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal6);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 0.0d + "'", double8 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal9);
    }

    @Test
    public void test04110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04110");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-101), 35.0f, 35.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 35.0f + "'", float3 == 35.0f);
    }

    @Test
    public void test04111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04111");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", (long) (short) 1);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 1L + "'", long2 == 1L);
    }

    @Test
    public void test04112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04112");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 100, (short) 0, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test04113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04113");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-99), (double) (-90.0f), 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test04114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04114");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 100, 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test04115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04115");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 10, (short) 100, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test04116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04116");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 32L, (-9.0d), (double) ' ');
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 32.0d + "'", double3 == 32.0d);
    }

    @Test
    public void test04117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04117");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) '4', 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04118");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-90), (float) 11L, 101.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-90.0f) + "'", float3 == (-90.0f));
    }

    @Test
    public void test04119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04119");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) -1, (byte) -1, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 1 + "'", byte3 == (byte) 1);
    }

    @Test
    public void test04120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04120");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-10L), (double) (-10.0f), (double) (-2147483648L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-2.147483648E9d) + "'", double3 == (-2.147483648E9d));
    }

    @Test
    public void test04121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04121");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-10.0f), 0, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (-9), roundingMode5);
        java.math.BigDecimal bigDecimal7 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertNotNull(bigDecimal7);
    }

    @Test
    public void test04122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04122");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (short) 1, 52, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test04123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04123");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 0, (short) 100, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test04124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04124");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) 9);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 9.0f + "'", float2 == 9.0f);
    }

    @Test
    public void test04125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04125");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) 0, (long) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04126");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 101.0f);
        java.math.RoundingMode roundingMode3 = null;
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, 0, roundingMode3);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test04127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04127");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-99L), (long) 32, (long) (short) 100);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test04128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04128");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 10, 90, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04129");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (byte) 0, (long) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04130");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-90), (float) 97, (float) (-101));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 97.0f + "'", float3 == 97.0f);
    }

    @Test
    public void test04131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04131");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-1L), (float) (byte) 100, 101.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test04132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04132");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-2147483648L), (long) (-99), (long) (byte) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
    }

    @Test
    public void test04133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04133");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (-10), (long) (-1), (long) 97);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
    }

    @Test
    public void test04134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04134");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 1, (short) 100, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test04135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04135");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-99L), (long) 2, 99L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 99L + "'", long3 == 99L);
    }

    @Test
    public void test04136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04136");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (-100), (-1L), (long) 1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test04137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04137");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-10L), (long) '4', 32L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52L + "'", long3 == 52L);
    }

    @Test
    public void test04138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04138");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.147483648E9d);
        java.math.RoundingMode roundingMode3 = null;
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, (-99), roundingMode3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) (short) 1);
        double double8 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) (-2));
        double double9 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal4);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.147483648E9d + "'", double6 == 2.147483648E9d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 2.147483648E9d + "'", double8 == 2.147483648E9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.147483648E9d + "'", double9 == 2.147483648E9d);
    }

    @Test
    public void test04139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04139");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (byte) 10, (double) (-1), (double) 100.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 100.0d + "'", double3 == 100.0d);
    }

    @Test
    public void test04140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04140");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-9.0d), 2, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (-99.0d));
        java.math.RoundingMode roundingMode7 = null;
        java.math.BigDecimal bigDecimal8 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 11, roundingMode7);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-9.0d) + "'", double5 == (-9.0d));
        org.junit.Assert.assertNotNull(bigDecimal8);
    }

    @Test
    public void test04141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04141");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (short) -1, (double) (-11L), (double) 9L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-11.0d) + "'", double3 == (-11.0d));
    }

    @Test
    public void test04142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04142");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f, (int) (byte) -1, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (-11), roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test04143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04143");
        double[] doubleArray3 = new double[] { '#', 32.0d, 90 };
        double double4 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double5 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.max(doubleArray3);
        double double7 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double8 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double9 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        double double10 = org.apache.commons.lang3.math.NumberUtils.min(doubleArray3);
        java.lang.Class<?> wildcardClass11 = doubleArray3.getClass();
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 35.0d, 32.0d, 90.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 32.0d + "'", double4 == 32.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 32.0d + "'", double5 == 32.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 90.0d + "'", double6 == 90.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 32.0d + "'", double7 == 32.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 32.0d + "'", double8 == 32.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 32.0d + "'", double9 == 32.0d);
        org.junit.Assert.assertTrue("'" + double10 + "' != '" + 32.0d + "'", double10 == 32.0d);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test04144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04144");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) -1, (byte) -1, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test04145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04145");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int9 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int10 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int11 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int12 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int13 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 32 + "'", int7 == 32);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 32 + "'", int10 == 32);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 32 + "'", int11 == 32);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 100 + "'", int12 == 100);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 32 + "'", int13 == 32);
    }

    @Test
    public void test04146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04146");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 90L, 97.0d, (double) (-11));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
    }

    @Test
    public void test04147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04147");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(100, (int) (short) 10, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test04148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04148");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 52L, (double) 90L, (double) 101L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 101.0d + "'", double3 == 101.0d);
    }

    @Test
    public void test04149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04149");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 1.0f, (double) 11, (double) (-11));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 11.0d + "'", double3 == 11.0d);
    }

    @Test
    public void test04150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04150");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-1), (float) (byte) 0, (float) (-90L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-90.0f) + "'", float3 == (-90.0f));
    }

    @Test
    public void test04151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04151");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 97, 2147483647L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04152");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 1, 0L, (long) 100);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test04153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04153");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 9, (long) (-11), (long) 99);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-11L) + "'", long3 == (-11L));
    }

    @Test
    public void test04154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04154");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-9), (float) 100, 10.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-9.0f) + "'", float3 == (-9.0f));
    }

    @Test
    public void test04155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04155");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(1, 0, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04156");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-99L), (-10L), (long) 2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 2L + "'", long3 == 2L);
    }

    @Test
    public void test04157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04157");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(1, (int) 'a', (-101));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-101) + "'", int3 == (-101));
    }

    @Test
    public void test04158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04158");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 9, (float) (short) 100, (float) (short) -1);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test04159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04159");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-100), 1, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test04160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04160");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) (-101L));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-101.0d) + "'", double2 == (-101.0d));
    }

    @Test
    public void test04161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04161");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-101), (double) 90L, (double) (-101));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 90.0d + "'", double3 == 90.0d);
    }

    @Test
    public void test04162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04162");
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) 1, (byte) 10, (byte) 10, (byte) 100 };
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte11 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) 1, (byte) 10, (byte) 10, (byte) 100 });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 0 + "'", byte6 == (byte) 0);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 100 + "'", byte7 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 100 + "'", byte8 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) 100 + "'", byte9 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) 100 + "'", byte10 == (byte) 100);
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 0 + "'", byte11 == (byte) 0);
    }

    @Test
    public void test04163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04163");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(0, 1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test04164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04164");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-10L), (-10.0f), (float) (-2L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-10.0f) + "'", float3 == (-10.0f));
    }

    @Test
    public void test04165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04165");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 97, 35.0d, (double) (-101));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
    }

    @Test
    public void test04166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04166");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-1), (-9), 11);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 11 + "'", int3 == 11);
    }

    @Test
    public void test04167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04167");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 52, (-100L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04168");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(97, 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04169");
        byte[] byteArray4 = new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        byte byte5 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray4);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte11 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte12 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        java.lang.Class<?> wildcardClass13 = byteArray4.getClass();
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 1 + "'", byte5 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) -1 + "'", byte6 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 1 + "'", byte7 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 1 + "'", byte8 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) 1 + "'", byte9 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) 1 + "'", byte10 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte12 + "' != '" + (byte) 1 + "'", byte12 == (byte) 1);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test04170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04170");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(99, 0, (-99));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 99 + "'", int3 == 99);
    }

    @Test
    public void test04171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04171");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 10, (-99), 9);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test04172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04172");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-10), 0, (-10));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-10) + "'", int3 == (-10));
    }

    @Test
    public void test04173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04173");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.0E9d, (int) (byte) 10, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, 0.0d);
        java.lang.Class<?> wildcardClass7 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 2.0E9d + "'", double4 == 2.0E9d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.0E9d + "'", double6 == 2.0E9d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test04174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04174");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(52.0d, (double) 35.0f, (double) (-11.0f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-11.0d) + "'", double3 == (-11.0d));
    }

    @Test
    public void test04175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04175");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (short) -1, (float) 35, (float) (-90));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-90.0f) + "'", float3 == (-90.0f));
    }

    @Test
    public void test04176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04176");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-9.0f), (double) (-2.0f), (double) 90.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 90.0d + "'", double3 == 90.0d);
    }

    @Test
    public void test04177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04177");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 0, (byte) 0, (byte) -1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 0 + "'", byte3 == (byte) 0);
    }

    @Test
    public void test04178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04178");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) -1, (short) 10, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04179");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) (-10.0f));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-10.0d) + "'", double2 == (-10.0d));
    }

    @Test
    public void test04180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04180");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 9.0f, 2.0E9d, (double) (-90.0f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-90.0d) + "'", double3 == (-90.0d));
    }

    @Test
    public void test04181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04181");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) -1, 101, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 101 + "'", int3 == 101);
    }

    @Test
    public void test04182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04182");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 99.0f, (double) (-10L), 1.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 99.0d + "'", double3 == 99.0d);
    }

    @Test
    public void test04183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04183");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-2147483648L), 90.0f, (float) (short) 10);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-2.1474836E9f) + "'", float3 == (-2.1474836E9f));
    }

    @Test
    public void test04184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04184");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 32L, (double) (-2.1474836E9f), (double) (-9.0f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 32.0d + "'", double3 == 32.0d);
    }

    @Test
    public void test04185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04185");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (short) 10, (double) (-2L), 97.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
    }

    @Test
    public void test04186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04186");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 0, (short) 0, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test04187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04187");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(0.0d, (double) 99L, (-90.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-90.0d) + "'", double3 == (-90.0d));
    }

    @Test
    public void test04188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04188");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 100, (float) 1, (float) 35);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test04189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04189");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-11L), (-101L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04190");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (byte) -1, (long) (byte) 1, 97L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
    }

    @Test
    public void test04191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04191");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) '4', (long) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04192");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) 'a');
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 97.0d + "'", double2 == 97.0d);
    }

    @Test
    public void test04193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04193");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d, (-11), roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        java.lang.Class<?> wildcardClass5 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test04194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04194");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (byte) 1, (long) '#', (long) (short) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
    }

    @Test
    public void test04195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04195");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 'a', 52L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04196");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.0d, (int) (byte) 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04197");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (-1), (long) (short) 0, 90L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 90L + "'", long3 == 90L);
    }

    @Test
    public void test04198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04198");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) '4', (double) 97, (double) 97L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 52.0d + "'", double3 == 52.0d);
    }

    @Test
    public void test04199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04199");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-101.0d));
        java.math.RoundingMode roundingMode3 = null;
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, (-11), roundingMode3);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test04200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04200");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 11, (-101.0d), (double) 10.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 11.0d + "'", double3 == 11.0d);
    }

    @Test
    public void test04201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04201");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-2.0f), (double) (byte) 1, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-2.0d) + "'", double3 == (-2.0d));
    }

    @Test
    public void test04202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04202");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-10.0d), 99, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04203");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (-99), 2L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04204");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 2, 101L, (-90L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 101L + "'", long3 == 101L);
    }

    @Test
    public void test04205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04205");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(90, (int) '#', (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
    }

    @Test
    public void test04206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04206");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 97L, 0.0f, 90.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test04207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04207");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 100, (-101), (-101));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-101) + "'", int3 == (-101));
    }

    @Test
    public void test04208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04208");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) ' ');
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 32.0d + "'", double2 == 32.0d);
    }

    @Test
    public void test04209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04209");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) -1, 35.0f, 35.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test04210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04210");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) -1, 99, 32);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 99 + "'", int3 == 99);
    }

    @Test
    public void test04211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04211");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 99, (long) 90, (long) (-2));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-2L) + "'", long3 == (-2L));
    }

    @Test
    public void test04212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04212");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 0, (int) (short) 100, 9);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test04213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04213");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(0.0d, (double) 97.0f, (double) 10L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test04214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04214");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (short) 0, (int) '#', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04215");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-9), (double) 32, (double) 0L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test04216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04216");
        java.math.RoundingMode roundingMode2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal("", 35, roundingMode2);
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: A blank string is not a valid number");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04217");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (byte) 1, 10.0f, (float) (-99L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-99.0f) + "'", float3 == (-99.0f));
    }

    @Test
    public void test04218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04218");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 10.0d, (int) 'a', roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (-1));
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double8 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (-100L));
        java.lang.Class<?> wildcardClass9 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 10.0d + "'", double5 == 10.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 10.0d + "'", double8 == 10.0d);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test04219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04219");
        float[] floatArray3 = new float[] { 10L, 100, (short) -1 };
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float5 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float6 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float7 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float8 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float9 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float10 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float11 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float12 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 10.0f, 100.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + (-1.0f) + "'", float4 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float5 + "' != '" + 100.0f + "'", float5 == 100.0f);
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + 100.0f + "'", float6 == 100.0f);
        org.junit.Assert.assertTrue("'" + float7 + "' != '" + (-1.0f) + "'", float7 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float8 + "' != '" + (-1.0f) + "'", float8 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float9 + "' != '" + (-1.0f) + "'", float9 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float10 + "' != '" + (-1.0f) + "'", float10 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float11 + "' != '" + 100.0f + "'", float11 == 100.0f);
        org.junit.Assert.assertTrue("'" + float12 + "' != '" + 100.0f + "'", float12 == 100.0f);
    }

    @Test
    public void test04220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04220");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(0L, (long) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04221");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 35.0f, 2, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 35.0d + "'", double4 == 35.0d);
    }

    @Test
    public void test04222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04222");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 0, (-11L), 90L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-11L) + "'", long3 == (-11L));
    }

    @Test
    public void test04223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04223");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-9L), (float) '#', (float) 97L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 97.0f + "'", float3 == 97.0f);
    }

    @Test
    public void test04224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04224");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-2), 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04225");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, 2, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        java.math.RoundingMode roundingMode6 = null;
        java.math.BigDecimal bigDecimal7 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 11, roundingMode6);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 0.0d + "'", double4 == 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal7);
    }

    @Test
    public void test04226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04226");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) -1, (byte) -1, (byte) 0);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) -1 + "'", byte3 == (byte) -1);
    }

    @Test
    public void test04227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04227");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-101.0f), 10, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (-99), roundingMode5);
        double double8 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (-101));
        java.math.BigDecimal bigDecimal9 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + (-101.0d) + "'", double8 == (-101.0d));
        org.junit.Assert.assertNotNull(bigDecimal9);
    }

    @Test
    public void test04228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04228");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 11, (float) (byte) -1, 35.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-1.0f) + "'", float3 == (-1.0f));
    }

    @Test
    public void test04229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04229");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 1, (long) 99, (-2L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-2L) + "'", long3 == (-2L));
    }

    @Test
    public void test04230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04230");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 32.0f, (-90), roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test04231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04231");
        byte[] byteArray5 = new byte[] { (byte) -1, (byte) 0, (byte) 10, (byte) -1, (byte) -1 };
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        java.lang.Class<?> wildcardClass11 = byteArray5.getClass();
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) -1, (byte) 0, (byte) 10, (byte) -1, (byte) -1 });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) -1 + "'", byte6 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 10 + "'", byte7 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 10 + "'", byte8 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) -1 + "'", byte9 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) 10 + "'", byte10 == (byte) 10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test04232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04232");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 0, 100L, 90L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
    }

    @Test
    public void test04233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04233");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 52L, (float) 32, 35.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 52.0f + "'", float3 == 52.0f);
    }

    @Test
    public void test04234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04234");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 10, 100, (-90));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test04235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04235");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 10.0d, (int) 'a', roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (-1));
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double8 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (-100L));
        double double9 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 10.0d + "'", double5 == 10.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 10.0d + "'", double8 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 10.0d + "'", double9 == 10.0d);
    }

    @Test
    public void test04236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04236");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-90L), (double) 101L, (double) (short) -1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-90.0d) + "'", double3 == (-90.0d));
    }

    @Test
    public void test04237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04237");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 90.0f, 1, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (-99), roundingMode5);
        double double7 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double9 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, 101.0d);
        java.math.BigDecimal bigDecimal10 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 90.0d + "'", double7 == 90.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 90.0d + "'", double9 == 90.0d);
        org.junit.Assert.assertNotNull(bigDecimal10);
    }

    @Test
    public void test04238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04238");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(90.0f, (float) 2L, (-2.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-2.0f) + "'", float3 == (-2.0f));
    }

    @Test
    public void test04239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04239");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 90, 101.0f, (float) 0);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test04240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04240");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 1, (-99), 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test04241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04241");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-9L), (float) 'a', (-1.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 97.0f + "'", float3 == 97.0f);
    }

    @Test
    public void test04242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04242");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 1.0d, (-10), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04243");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-2L), (long) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04244");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-90L), 32.0d, (double) (byte) -1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-90.0d) + "'", double3 == (-90.0d));
    }

    @Test
    public void test04245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04245");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 100, (short) 100, (short) (byte) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test04246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04246");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", 35L);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 35L + "'", long2 == 35L);
    }

    @Test
    public void test04247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04247");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(35L, (long) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04248");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((-1.0f), (float) 0, 2.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.0f + "'", float3 == 2.0f);
    }

    @Test
    public void test04249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04249");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.min((byte) 1, (byte) 100, (byte) 1);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 1 + "'", byte3 == (byte) 1);
    }

    @Test
    public void test04250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04250");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (-100.0d));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-100.0d) + "'", double2 == (-100.0d));
    }

    @Test
    public void test04251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04251");
        byte[] byteArray2 = new byte[] { (byte) 10, (byte) -1 };
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max(byteArray2);
        byte byte4 = org.apache.commons.lang3.math.NumberUtils.min(byteArray2);
        byte byte5 = org.apache.commons.lang3.math.NumberUtils.max(byteArray2);
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.max(byteArray2);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.min(byteArray2);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.min(byteArray2);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.max(byteArray2);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.max(byteArray2);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10, (byte) -1 });
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 10 + "'", byte3 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte4 + "' != '" + (byte) -1 + "'", byte4 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 10 + "'", byte5 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 10 + "'", byte6 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) -1 + "'", byte7 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) -1 + "'", byte8 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) 10 + "'", byte9 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) 10 + "'", byte10 == (byte) 10);
    }

    @Test
    public void test04252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04252");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(97, (-2), (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test04253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04253");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) (byte) -1, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04254");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 10.0f, (-11), roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 90.0f);
        double double7 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 35L);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 0.0d + "'", double7 == 0.0d);
    }

    @Test
    public void test04255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04255");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 99.0f, 100, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04256");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 2.1474836E9f, (double) 52L, (double) (-9L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test04257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04257");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(35, (-9));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04258");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((-101L), (long) (-11), (-2147483648L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-2147483648L) + "'", long3 == (-2147483648L));
    }

    @Test
    public void test04259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04259");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) ' ', 90, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 90 + "'", int3 == 90);
    }

    @Test
    public void test04260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04260");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(99, (-11));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04261");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-2147483648L), (long) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04262");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int9 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int10 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int11 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int12 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int13 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int14 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 32 + "'", int7 == 32);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 32 + "'", int9 == 32);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 32 + "'", int12 == 32);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 32 + "'", int14 == 32);
    }

    @Test
    public void test04263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04263");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("hi!", (-10L));
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + (-10L) + "'", long2 == (-10L));
    }

    @Test
    public void test04264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04264");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(52L, (long) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04265");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (short) 1, (-11), (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-11) + "'", int3 == (-11));
    }

    @Test
    public void test04266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04266");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(101, 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04267");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 100, (short) 0, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test04268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04268");
        long long2 = org.apache.commons.lang3.math.NumberUtils.toLong("", 97L);
        org.junit.Assert.assertTrue("'" + long2 + "' != '" + 97L + "'", long2 == 97L);
    }

    @Test
    public void test04269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04269");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 9, 52L, 97L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
    }

    @Test
    public void test04270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04270");
        float[] floatArray1 = new float[] { 100L };
        float float2 = org.apache.commons.lang3.math.NumberUtils.min(floatArray1);
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(floatArray1);
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray1);
        float float5 = org.apache.commons.lang3.math.NumberUtils.max(floatArray1);
        float float6 = org.apache.commons.lang3.math.NumberUtils.min(floatArray1);
        java.lang.Class<?> wildcardClass7 = floatArray1.getClass();
        org.junit.Assert.assertNotNull(floatArray1);
        org.junit.Assert.assertArrayEquals(floatArray1, new float[] { 100.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 100.0f + "'", float2 == 100.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + 100.0f + "'", float4 == 100.0f);
        org.junit.Assert.assertTrue("'" + float5 + "' != '" + 100.0f + "'", float5 == 100.0f);
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + 100.0f + "'", float6 == 100.0f);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test04271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04271");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 100.0d);
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.RoundingMode roundingMode4 = null;
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal2, (-99), roundingMode4);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertNotNull(bigDecimal5);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test04272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04272");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (byte) 100, 100.0f, (float) 2);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test04273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04273");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-11), (-9), (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test04274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04274");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) (-1.0f));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-1.0d) + "'", double2 == (-1.0d));
    }

    @Test
    public void test04275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04275");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 90.0f, 1, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, (-99), roundingMode5);
        double double7 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double8 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertTrue("'" + double7 + "' != '" + 90.0d + "'", double7 == 90.0d);
        org.junit.Assert.assertTrue("'" + double8 + "' != '" + 90.0d + "'", double8 == 90.0d);
    }

    @Test
    public void test04276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04276");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 90.0d, (int) 'a', roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 90.0d + "'", double4 == 90.0d);
    }

    @Test
    public void test04277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04277");
        long[] longArray6 = new long[] { 2147483647L, '#', (-101), 90, (short) 10, (-2147483648L) };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long10 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long11 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long12 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long13 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long14 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long15 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long16 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long17 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long18 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long19 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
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
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + (-2147483648L) + "'", long15 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + (-2147483648L) + "'", long16 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 2147483647L + "'", long17 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 2147483647L + "'", long18 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long19 + "' != '" + (-2147483648L) + "'", long19 == (-2147483648L));
    }

    @Test
    public void test04278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04278");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (byte) 10, (double) 100.0f, (double) '4');
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 10.0d + "'", double3 == 10.0d);
    }

    @Test
    public void test04279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04279");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) (-90));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-90.0d) + "'", double2 == (-90.0d));
    }

    @Test
    public void test04280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04280");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(101, (int) (byte) -1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04281");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 52, (float) 99, (-90.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 99.0f + "'", float3 == 99.0f);
    }

    @Test
    public void test04282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04282");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) (-90.0f));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-90.0d) + "'", double2 == (-90.0d));
    }

    @Test
    public void test04283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04283");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (short) 10, (int) ' ', 99);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test04284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04284");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-9), (-101), (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-101) + "'", int3 == (-101));
    }

    @Test
    public void test04285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04285");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 100, (short) (byte) 1, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test04286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04286");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (short) 10, (float) (byte) 1, 32.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test04287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04287");
        int[] intArray4 = new int[] { 100, 100, 'a', ' ' };
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int7 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int9 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int10 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int11 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int12 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
        int int13 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int14 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int15 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int16 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new int[] { 100, 100, 97, 32 });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 32 + "'", int6 == 32);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 32 + "'", int8 == 32);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 32 + "'", int10 == 32);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 32 + "'", int11 == 32);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 32 + "'", int12 == 32);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 100 + "'", int14 == 100);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 100 + "'", int15 == 100);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 100 + "'", int16 == 100);
    }

    @Test
    public void test04288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04288");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-10.0f), 101, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04289");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 2147483647L, (double) 101, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483647E9d + "'", double3 == 2.147483647E9d);
    }

    @Test
    public void test04290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04290");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-1L), (long) (-100), 99L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 99L + "'", long3 == 99L);
    }

    @Test
    public void test04291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04291");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 35.0f, (int) (byte) 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04292");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d, (-101), roundingMode2);
        java.lang.Class<?> wildcardClass4 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test04293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04293");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(2L, (long) (-11), 52L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52L + "'", long3 == 52L);
    }

    @Test
    public void test04294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04294");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(2147483647L, (long) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04295");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(100, 97, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test04296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04296");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 99L, (float) 0, (-10.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-10.0f) + "'", float3 == (-10.0f));
    }

    @Test
    public void test04297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04297");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) '4', 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test04298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04298");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 0.0d, 100, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04299");
        int[] intArray2 = new int[] { (byte) 10, 90 };
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int4 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int7 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int9 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int10 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int11 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int12 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        java.lang.Class<?> wildcardClass13 = intArray2.getClass();
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] { 10, 90 });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 90 + "'", int4 == 90);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 90 + "'", int7 == 90);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 90 + "'", int9 == 90);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 90 + "'", int11 == 90);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 90 + "'", int12 == 90);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test04300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04300");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 97.0f, (int) '#', roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04301");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (-90), (-11L), 52L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52L + "'", long3 == 52L);
    }

    @Test
    public void test04302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04302");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-1.0d));
        java.math.RoundingMode roundingMode3 = null;
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, (int) ' ', roundingMode3);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test04303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04303");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 1, (short) (byte) 0, (short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 1 + "'", short3 == (short) 1);
    }

    @Test
    public void test04304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04304");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (short) 100, 11, (-11));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-11) + "'", int3 == (-11));
    }

    @Test
    public void test04305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04305");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 35, (long) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04306");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-11L), (long) (-9));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04307");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 52, (double) 1L, (double) '#');
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 52.0d + "'", double3 == 52.0d);
    }

    @Test
    public void test04308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04308");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 2.1474836E9f, (double) (-10), (double) 35);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-10.0d) + "'", double3 == (-10.0d));
    }

    @Test
    public void test04309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04309");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-1L), 9L, (long) (byte) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 9L + "'", long3 == 9L);
    }

    @Test
    public void test04310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04310");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 32L, (double) 0, (double) (byte) 10);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test04311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04311");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) 11L);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 11.0d + "'", double2 == 11.0d);
    }

    @Test
    public void test04312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04312");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 100.0f, (double) (short) 100, (double) 99.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 100.0d + "'", double3 == 100.0d);
    }

    @Test
    public void test04313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04313");
        short[] shortArray2 = new short[] { (byte) -1, (byte) 0 };
        short short3 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short4 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short5 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        short short6 = org.apache.commons.lang3.math.NumberUtils.min(shortArray2);
        short short7 = org.apache.commons.lang3.math.NumberUtils.max(shortArray2);
        java.lang.Class<?> wildcardClass8 = shortArray2.getClass();
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] { (short) -1, (short) 0 });
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
        org.junit.Assert.assertTrue("'" + short4 + "' != '" + (short) 0 + "'", short4 == (short) 0);
        org.junit.Assert.assertTrue("'" + short5 + "' != '" + (short) 0 + "'", short5 == (short) 0);
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) -1 + "'", short6 == (short) -1);
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) 0 + "'", short7 == (short) 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test04314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04314");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (short) -1, (long) 2, (long) 0);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 2L + "'", long3 == 2L);
    }

    @Test
    public void test04315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04315");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((-90.0d), (-100.0d), 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
    }

    @Test
    public void test04316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04316");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(52, (-99), (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-99) + "'", int3 == (-99));
    }

    @Test
    public void test04317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04317");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 97, (long) (-90));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04318");
        short[] shortArray5 = new short[] { (short) 10, (short) 0, (byte) 0, (byte) 1, (short) 0 };
        short short6 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short7 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short8 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short9 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short10 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short11 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short12 = org.apache.commons.lang3.math.NumberUtils.max(shortArray5);
        short short13 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short14 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        short short15 = org.apache.commons.lang3.math.NumberUtils.min(shortArray5);
        java.lang.Class<?> wildcardClass16 = shortArray5.getClass();
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) 10, (short) 0, (short) 0, (short) 1, (short) 0 });
        org.junit.Assert.assertTrue("'" + short6 + "' != '" + (short) 0 + "'", short6 == (short) 0);
        org.junit.Assert.assertTrue("'" + short7 + "' != '" + (short) 0 + "'", short7 == (short) 0);
        org.junit.Assert.assertTrue("'" + short8 + "' != '" + (short) 10 + "'", short8 == (short) 10);
        org.junit.Assert.assertTrue("'" + short9 + "' != '" + (short) 10 + "'", short9 == (short) 10);
        org.junit.Assert.assertTrue("'" + short10 + "' != '" + (short) 0 + "'", short10 == (short) 0);
        org.junit.Assert.assertTrue("'" + short11 + "' != '" + (short) 10 + "'", short11 == (short) 10);
        org.junit.Assert.assertTrue("'" + short12 + "' != '" + (short) 10 + "'", short12 == (short) 10);
        org.junit.Assert.assertTrue("'" + short13 + "' != '" + (short) 0 + "'", short13 == (short) 0);
        org.junit.Assert.assertTrue("'" + short14 + "' != '" + (short) 0 + "'", short14 == (short) 0);
        org.junit.Assert.assertTrue("'" + short15 + "' != '" + (short) 0 + "'", short15 == (short) 0);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test04319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04319");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 35, 52L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04320");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 35.0d, (-100), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04321");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 10, (short) (byte) 0, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test04322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04322");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((-101.0d), (double) 11, 100.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-101.0d) + "'", double3 == (-101.0d));
    }

    @Test
    public void test04323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04323");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 10, (short) 10, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 10 + "'", short3 == (short) 10);
    }

    @Test
    public void test04324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04324");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 0, (short) -1, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04325");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 35L, (float) (byte) -1, (-9.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 35.0f + "'", float3 == 35.0f);
    }

    @Test
    public void test04326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04326");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (short) 0, 11, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 11 + "'", int3 == 11);
    }

    @Test
    public void test04327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04327");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 0, (short) (byte) 100, (short) (byte) 1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test04328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04328");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-100.0f), 99, roundingMode2);
        java.lang.Class<?> wildcardClass4 = bigDecimal3.getClass();
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test04329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04329");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) (-9));
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + (-9.0d) + "'", double2 == (-9.0d));
    }

    @Test
    public void test04330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04330");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (-90), (long) 90, (long) 2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 90L + "'", long3 == 90L);
    }

    @Test
    public void test04331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04331");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) 'a', 11);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04332");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 'a', (long) (short) 100, (long) ' ');
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test04333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04333");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-90), (long) 11, (-100L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-100L) + "'", long3 == (-100L));
    }

    @Test
    public void test04334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04334");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 2, 0L, 32L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
    }

    @Test
    public void test04335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04335");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(52.0f, (float) (-10L), (float) (-9L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 52.0f + "'", float3 == 52.0f);
    }

    @Test
    public void test04336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04336");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 100, (long) (-11), (long) (byte) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
    }

    @Test
    public void test04337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04337");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (byte) 1, (long) (short) 100, (long) 97);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test04338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04338");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-2L), (double) 35L, (double) (-2147483648L));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 35.0d + "'", double3 == 35.0d);
    }

    @Test
    public void test04339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04339");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(9.0d, 0.0d, (double) 0.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test04340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04340");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-99.0d), 11, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04341");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) '4', (int) (byte) 10, (-11));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-11) + "'", int3 == (-11));
    }

    @Test
    public void test04342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04342");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 2.0f, (double) (-100L), (-101.0d));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-101.0d) + "'", double3 == (-101.0d));
    }

    @Test
    public void test04343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04343");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-9.0f), (-90), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04344");
        int[] intArray2 = new int[] { (-1), (short) 1 };
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int4 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int5 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] { (-1), 1 });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test04345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04345");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(0, 2, 52);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04346");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 101, (-2.0d), 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 101.0d + "'", double3 == 101.0d);
    }

    @Test
    public void test04347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04347");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(0.0f, (-99.0f), (-2.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-99.0f) + "'", float3 == (-99.0f));
    }

    @Test
    public void test04348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04348");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (short) 1, (-11), 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test04349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04349");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (byte) 0, (-99), 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-99) + "'", int3 == (-99));
    }

    @Test
    public void test04350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04350");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (short) 0, (long) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04351");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) (byte) -1, 11L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04352");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 100, (short) (byte) -1, (short) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04353");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-9), (-10L), (long) 97);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-10L) + "'", long3 == (-10L));
    }

    @Test
    public void test04354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04354");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-101), (int) ' ', (-11));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test04355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04355");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 52, 0L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04356");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 35, (long) (-99), (long) (short) 0);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-99L) + "'", long3 == (-99L));
    }

    @Test
    public void test04357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04357");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(35L, 0L, (long) '#');
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
    }

    @Test
    public void test04358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04358");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-1), 9L, 100L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
    }

    @Test
    public void test04359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04359");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d);
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, 0.0d);
        java.math.RoundingMode roundingMode7 = null;
        java.math.BigDecimal bigDecimal8 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1, (-9), roundingMode7);
        java.math.RoundingMode roundingMode10 = null;
        java.math.BigDecimal bigDecimal11 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal8, (int) (byte) 0, roundingMode10);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 97.0d + "'", double3 == 97.0d);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 97.0d + "'", double5 == 97.0d);
        org.junit.Assert.assertNotNull(bigDecimal8);
        org.junit.Assert.assertNotNull(bigDecimal11);
    }

    @Test
    public void test04360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04360");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-100L), 0.0d, 2.0E9d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
    }

    @Test
    public void test04361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04361");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (-2), (long) (byte) 10, (long) 35);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
    }

    @Test
    public void test04362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04362");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-99L), (float) 32L, (float) (-100L));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-100.0f) + "'", float3 == (-100.0f));
    }

    @Test
    public void test04363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04363");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) '4', 32L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04364");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-2), (double) (-9.0f), (double) (short) 1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-9.0d) + "'", double3 == (-9.0d));
    }

    @Test
    public void test04365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04365");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 101, (long) 11);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04366");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) '4', (-10), (-11));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test04367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04367");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 10, (short) 100, (short) (byte) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test04368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04368");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) 2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5);
        java.math.BigDecimal bigDecimal7 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5);
        double double9 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal5, (double) 2.1474836E9f);
        java.math.RoundingMode roundingMode11 = null;
        java.math.BigDecimal bigDecimal12 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5, (-90), roundingMode11);
        double double14 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal5, (double) (-90L));
        java.math.RoundingMode roundingMode16 = null;
        java.math.BigDecimal bigDecimal17 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5, 11, roundingMode16);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 1.0d + "'", double4 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal5);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertNotNull(bigDecimal7);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0d + "'", double9 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal12);
        org.junit.Assert.assertTrue("'" + double14 + "' != '" + 1.0d + "'", double14 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal17);
    }

    @Test
    public void test04369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04369");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-90), (int) '#', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test04370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04370");
        int[] intArray5 = new int[] { (-101), (short) 10, 90, (-99), 99 };
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray5);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray5);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray5);
        int int9 = org.apache.commons.lang3.math.NumberUtils.max(intArray5);
        int int10 = org.apache.commons.lang3.math.NumberUtils.max(intArray5);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { (-101), 10, 90, (-99), 99 });
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-101) + "'", int6 == (-101));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-101) + "'", int7 == (-101));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-101) + "'", int8 == (-101));
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 99 + "'", int9 == 99);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 99 + "'", int10 == 99);
    }

    @Test
    public void test04371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04371");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) (short) 0);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test04372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04372");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 1.0d, (int) '4', roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04373");
        float[] floatArray1 = new float[] { 100L };
        float float2 = org.apache.commons.lang3.math.NumberUtils.min(floatArray1);
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(floatArray1);
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray1);
        float float5 = org.apache.commons.lang3.math.NumberUtils.max(floatArray1);
        float float6 = org.apache.commons.lang3.math.NumberUtils.min(floatArray1);
        float float7 = org.apache.commons.lang3.math.NumberUtils.min(floatArray1);
        org.junit.Assert.assertNotNull(floatArray1);
        org.junit.Assert.assertArrayEquals(floatArray1, new float[] { 100.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 100.0f + "'", float2 == 100.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + 100.0f + "'", float4 == 100.0f);
        org.junit.Assert.assertTrue("'" + float5 + "' != '" + 100.0f + "'", float5 == 100.0f);
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + 100.0f + "'", float6 == 100.0f);
        org.junit.Assert.assertTrue("'" + float7 + "' != '" + 100.0f + "'", float7 == 100.0f);
    }

    @Test
    public void test04374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04374");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-90), 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04375");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(90, (-99));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04376");
        byte[] byteArray4 = new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        byte byte5 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.min(byteArray4);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.min(byteArray4);
        byte byte11 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte12 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        java.lang.Class<?> wildcardClass13 = byteArray4.getClass();
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 1 + "'", byte5 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 1 + "'", byte6 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) -1 + "'", byte7 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 1 + "'", byte8 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) 1 + "'", byte9 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) -1 + "'", byte10 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 1 + "'", byte11 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte12 + "' != '" + (byte) 1 + "'", byte12 == (byte) 1);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test04377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04377");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-9.0f), 32, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04378");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) (short) 1, (-100), (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-100) + "'", int3 == (-100));
    }

    @Test
    public void test04379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04379");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-90), (-10), (-9));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-90) + "'", int3 == (-90));
    }

    @Test
    public void test04380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04380");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(100, (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04381");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(2, 101, 101);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 101 + "'", int3 == 101);
    }

    @Test
    public void test04382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04382");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-2.0f), 11, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04383");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(52L, (long) (-99), (long) (byte) 1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-99L) + "'", long3 == (-99L));
    }

    @Test
    public void test04384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04384");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-11L), (long) 9, 99L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 99L + "'", long3 == 99L);
    }

    @Test
    public void test04385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04385");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-100.0d), (int) (short) 0, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) (-11L));
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-100.0d) + "'", double5 == (-100.0d));
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + (-100.0d) + "'", double6 == (-100.0d));
    }

    @Test
    public void test04386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04386");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(9L, 11L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04387");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 90L, 2.147483648E9d, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.147483648E9d + "'", double3 == 2.147483648E9d);
    }

    @Test
    public void test04388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04388");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 52.0f, 2, roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (double) 97);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 52.0d + "'", double4 == 52.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 52.0d + "'", double6 == 52.0d);
    }

    @Test
    public void test04389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04389");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-1.0f), (-9), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04390");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-2.0d), (int) '#', roundingMode2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + (-2.0d) + "'", double4 == (-2.0d));
    }

    @Test
    public void test04391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04391");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-2147483648L), (long) 9);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04392");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(10, (-99), (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test04393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04393");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) 32, (long) (-2), 0L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32L + "'", long3 == 32L);
    }

    @Test
    public void test04394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04394");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(2, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04395");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((-11.0f), (float) 90L, (float) 11L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-11.0f) + "'", float3 == (-11.0f));
    }

    @Test
    public void test04396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04396");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d);
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal2);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04397");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-10), (long) 2, (long) 'a');
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-10L) + "'", long3 == (-10L));
    }

    @Test
    public void test04398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04398");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(0L, 35L, (long) (short) -1);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
    }

    @Test
    public void test04399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04399");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max(52.0d, (double) 90L, (double) (-2.0f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 90.0d + "'", double3 == 90.0d);
    }

    @Test
    public void test04400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04400");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(32, 100, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test04401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04401");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) 2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        double double6 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) (-90L));
        java.math.BigDecimal bigDecimal7 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.BigDecimal bigDecimal8 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal7);
        java.math.RoundingMode roundingMode10 = null;
        java.math.BigDecimal bigDecimal11 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal7, 9, roundingMode10);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal4);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 1.0d + "'", double6 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal7);
        org.junit.Assert.assertNotNull(bigDecimal8);
        org.junit.Assert.assertNotNull(bigDecimal11);
    }

    @Test
    public void test04402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04402");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(1L, (-101L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04403");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 10, (byte) -1, (byte) 100);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test04404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04404");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(2L, (-99L), (long) 90);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-99L) + "'", long3 == (-99L));
    }

    @Test
    public void test04405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04405");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("", (float) (byte) 0);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 0.0f + "'", float2 == 0.0f);
    }

    @Test
    public void test04406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04406");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 1, (short) (byte) 0, (short) 10);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test04407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04407");
        int[] intArray2 = new int[] { (byte) 10, 90 };
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int4 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int6 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int7 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int9 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int10 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int11 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int12 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int13 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int14 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int15 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int16 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int17 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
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
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 90 + "'", int11 == 90);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 90 + "'", int12 == 90);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 90 + "'", int14 == 90);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10 + "'", int15 == 10);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 90 + "'", int16 == 90);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 10 + "'", int17 == 10);
    }

    @Test
    public void test04408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04408");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-1.0f), (double) 101.0f, (double) (-101.0f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 101.0d + "'", double3 == 101.0d);
    }

    @Test
    public void test04409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04409");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) (-101L), (-9.0f), 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-101.0f) + "'", float3 == (-101.0f));
    }

    @Test
    public void test04410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04410");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-101), (double) 100L, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 100.0d + "'", double3 == 100.0d);
    }

    @Test
    public void test04411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04411");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (byte) 0, (double) 10L, 10.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test04412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04412");
        float float2 = org.apache.commons.lang3.math.NumberUtils.toFloat("hi!", (float) (-101));
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + (-101.0f) + "'", float2 == (-101.0f));
    }

    @Test
    public void test04413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04413");
        long[] longArray6 = new long[] { 2147483647L, '#', (-101), 90, (short) 10, (-2147483648L) };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long10 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long11 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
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
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + (-2147483648L) + "'", long11 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 2147483647L + "'", long12 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + (-2147483648L) + "'", long13 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 2147483647L + "'", long14 == 2147483647L);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test04414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04414");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max(2.1474836E9f, (-1.0f), (-10.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.1474836E9f + "'", float3 == 2.1474836E9f);
    }

    @Test
    public void test04415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04415");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-99), (-101), (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-101) + "'", int3 == (-101));
    }

    @Test
    public void test04416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04416");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (byte) 0, (-1), 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test04417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04417");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((-9L), (long) 10, (long) 90);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 90L + "'", long3 == 90L);
    }

    @Test
    public void test04418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04418");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", 100.0d);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 100.0d + "'", double2 == 100.0d);
    }

    @Test
    public void test04419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04419");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 1.0f);
        double double3 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1, (double) 2);
        double double4 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal1);
        java.math.BigDecimal bigDecimal5 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5);
        java.math.BigDecimal bigDecimal7 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5);
        double double9 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal5, (double) 2.1474836E9f);
        java.math.RoundingMode roundingMode11 = null;
        java.math.BigDecimal bigDecimal12 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal5, (-90), roundingMode11);
        double double14 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal5, (double) (-90L));
        double double16 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal5, 0.0d);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 1.0d + "'", double3 == 1.0d);
        org.junit.Assert.assertTrue("'" + double4 + "' != '" + 1.0d + "'", double4 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal5);
        org.junit.Assert.assertNotNull(bigDecimal6);
        org.junit.Assert.assertNotNull(bigDecimal7);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0d + "'", double9 == 1.0d);
        org.junit.Assert.assertNotNull(bigDecimal12);
        org.junit.Assert.assertTrue("'" + double14 + "' != '" + 1.0d + "'", double14 == 1.0d);
        org.junit.Assert.assertTrue("'" + double16 + "' != '" + 1.0d + "'", double16 == 1.0d);
    }

    @Test
    public void test04420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04420");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 32.0d, (-99), roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test04421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04421");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-90L), (long) (-101));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04422");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((-90.0f), (float) 2147483647L, (-9.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-90.0f) + "'", float3 == (-90.0f));
    }

    @Test
    public void test04423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04423");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (short) 1, (-9L), 101L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-9L) + "'", long3 == (-9L));
    }

    @Test
    public void test04424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04424");
        int[] intArray2 = new int[] { (byte) 10, 90 };
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int4 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int5 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int6 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int7 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int8 = org.apache.commons.lang3.math.NumberUtils.min(intArray2);
        int int9 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        int int10 = org.apache.commons.lang3.math.NumberUtils.max(intArray2);
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] { 10, 90 });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 90 + "'", int4 == 90);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 90 + "'", int7 == 90);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 90 + "'", int9 == 90);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 90 + "'", int10 == 90);
    }

    @Test
    public void test04425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04425");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(52L, (-2L), (-10L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-10L) + "'", long3 == (-10L));
    }

    @Test
    public void test04426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04426");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (-10), (long) (byte) 10, 99L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 99L + "'", long3 == 99L);
    }

    @Test
    public void test04427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04427");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-101.0d), 0, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04428");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 2.0E9d, (-99), roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04429");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-2.0d), (int) (byte) -1, roundingMode2);
        java.math.RoundingMode roundingMode5 = null;
        java.math.BigDecimal bigDecimal6 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3, 10, roundingMode5);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal6);
    }

    @Test
    public void test04430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04430");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 0L, (float) (-99), (float) (byte) 0);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-99.0f) + "'", float3 == (-99.0f));
    }

    @Test
    public void test04431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04431");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 2L, (double) 11, (double) 11.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 2.0d + "'", double3 == 2.0d);
    }

    @Test
    public void test04432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04432");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((-100.0f), (float) (short) 1, (float) 2147483647L);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 2.1474836E9f + "'", float3 == 2.1474836E9f);
    }

    @Test
    public void test04433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04433");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(52, (int) ' ', (-10));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test04434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04434");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) 0.0f, (double) 11L, (double) (-101.0f));
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 11.0d + "'", double3 == 11.0d);
    }

    @Test
    public void test04435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04435");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 100.0f);
        java.lang.Class<?> wildcardClass2 = bigDecimal1.getClass();
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test04436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04436");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("", (double) 97.0f);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 97.0d + "'", double2 == 97.0d);
    }

    @Test
    public void test04437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04437");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min(2.147483647E9d, 0.0d, (double) (byte) 0);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test04438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04438");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) -1, (short) (byte) -1, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04439");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) 0, (short) (byte) -1, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04440");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) (byte) 100, (short) -1, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test04441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04441");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(9L, (long) 99, (long) (short) 10);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 99L + "'", long3 == 99L);
    }

    @Test
    public void test04442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04442");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max((double) (-100.0f), (double) 11L, (double) 10.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 11.0d + "'", double3 == 11.0d);
    }

    @Test
    public void test04443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04443");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 0, (short) (byte) -1, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 0 + "'", short3 == (short) 0);
    }

    @Test
    public void test04444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04444");
        short short3 = org.apache.commons.lang3.math.NumberUtils.min((short) (byte) 10, (short) 0, (short) -1);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) -1 + "'", short3 == (short) -1);
    }

    @Test
    public void test04445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04445");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-2147483648L), (float) 32L, 100.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 100.0f + "'", float3 == 100.0f);
    }

    @Test
    public void test04446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04446");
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
        int int14 = org.apache.commons.lang3.math.NumberUtils.max(intArray4);
        int int15 = org.apache.commons.lang3.math.NumberUtils.min(intArray4);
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 100 + "'", int14 == 100);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 32 + "'", int15 == 32);
    }

    @Test
    public void test04447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04447");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) '#', 0, (-9));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-9) + "'", int3 == (-9));
    }

    @Test
    public void test04448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04448");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) (-101.0d), (-1), roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (-2.147483648E9d));
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-100.0d) + "'", double5 == (-100.0d));
    }

    @Test
    public void test04449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04449");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 0, (short) -1, (short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test04450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04450");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((int) (short) 10, 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04451");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((int) ' ', (-100), (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-100) + "'", int3 == (-100));
    }

    @Test
    public void test04452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04452");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-90), 10, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-90) + "'", int3 == (-90));
    }

    @Test
    public void test04453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04453");
        byte byte3 = org.apache.commons.lang3.math.NumberUtils.max((byte) 10, (byte) 100, (byte) 10);
        org.junit.Assert.assertTrue("'" + byte3 + "' != '" + (byte) 100 + "'", byte3 == (byte) 100);
    }

    @Test
    public void test04454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04454");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (-11.0f), (double) 97, 35.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-11.0d) + "'", double3 == (-11.0d));
    }

    @Test
    public void test04455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04455");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-10), (int) (short) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test04456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04456");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max((long) (short) 10, (long) (-100), (-101L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
    }

    @Test
    public void test04457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04457");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) (byte) -1, (double) (-10), 32.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-10.0d) + "'", double3 == (-10.0d));
    }

    @Test
    public void test04458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04458");
        byte[] byteArray4 = new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        byte byte5 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.min(byteArray4);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.max(byteArray4);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.min(byteArray4);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.min(byteArray4);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 1 + "'", byte5 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) 1 + "'", byte6 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) -1 + "'", byte7 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 1 + "'", byte8 == (byte) 1);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) -1 + "'", byte9 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) -1 + "'", byte10 == (byte) -1);
    }

    @Test
    public void test04459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04459");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(11L, (long) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04460");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) 0.0f, (int) (short) 1, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, (-1.0d));
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 0.0d + "'", double5 == 0.0d);
    }

    @Test
    public void test04461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04461");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 100, (double) 52, 100.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 52.0d + "'", double3 == 52.0d);
    }

    @Test
    public void test04462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04462");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((-101), (int) '4', (-99));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test04463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04463");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max((int) (short) 10, 97, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test04464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04464");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-9.0f), (int) (short) -1, roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test04465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04465");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-2.0f), 97, roundingMode2);
        double double5 = org.apache.commons.lang3.math.NumberUtils.toDouble(bigDecimal3, 2.0d);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + (-2.0d) + "'", double5 == (-2.0d));
    }

    @Test
    public void test04466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04466");
        double double3 = org.apache.commons.lang3.math.NumberUtils.max(0.0d, (double) 1.0f, (double) '#');
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 35.0d + "'", double3 == 35.0d);
    }

    @Test
    public void test04467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04467");
        long[] longArray4 = new long[] { (short) 1, (byte) 10, (byte) -1, (byte) 10 };
        long long5 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long6 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray4);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray4);
        java.lang.Class<?> wildcardClass10 = longArray4.getClass();
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, (-1L), 10L });
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1L) + "'", long7 == (-1L));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10L + "'", long9 == 10L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test04468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04468");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 10, (-99L), (long) 52);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-99L) + "'", long3 == (-99L));
    }

    @Test
    public void test04469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04469");
        double double2 = org.apache.commons.lang3.math.NumberUtils.toDouble("hi!", (double) 11);
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 11.0d + "'", double2 == 11.0d);
    }

    @Test
    public void test04470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04470");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) 11, (long) (short) 1, (-2147483648L));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-2147483648L) + "'", long3 == (-2147483648L));
    }

    @Test
    public void test04471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04471");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 2, (-90.0f), 32.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-90.0f) + "'", float3 == (-90.0f));
    }

    @Test
    public void test04472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04472");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) '#', (float) (-99L), (float) 101);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-99.0f) + "'", float3 == (-99.0f));
    }

    @Test
    public void test04473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04473");
        byte[] byteArray5 = new byte[] { (byte) -1, (byte) 0, (byte) 10, (byte) -1, (byte) -1 };
        byte byte6 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte7 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte8 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte9 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte10 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte11 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte12 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte13 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte14 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte15 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        byte byte16 = org.apache.commons.lang3.math.NumberUtils.max(byteArray5);
        byte byte17 = org.apache.commons.lang3.math.NumberUtils.min(byteArray5);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) -1, (byte) 0, (byte) 10, (byte) -1, (byte) -1 });
        org.junit.Assert.assertTrue("'" + byte6 + "' != '" + (byte) -1 + "'", byte6 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte7 + "' != '" + (byte) 10 + "'", byte7 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte8 + "' != '" + (byte) 10 + "'", byte8 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte9 + "' != '" + (byte) 10 + "'", byte9 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte10 + "' != '" + (byte) -1 + "'", byte10 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte11 + "' != '" + (byte) 10 + "'", byte11 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte12 + "' != '" + (byte) 10 + "'", byte12 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte13 + "' != '" + (byte) 10 + "'", byte13 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte14 + "' != '" + (byte) -1 + "'", byte14 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte15 + "' != '" + (byte) -1 + "'", byte15 == (byte) -1);
        org.junit.Assert.assertTrue("'" + byte16 + "' != '" + (byte) 10 + "'", byte16 == (byte) 10);
        org.junit.Assert.assertTrue("'" + byte17 + "' != '" + (byte) -1 + "'", byte17 == (byte) -1);
    }

    @Test
    public void test04474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04474");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 101, 0L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04475");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(11, (int) '#', (-10));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-10) + "'", int3 == (-10));
    }

    @Test
    public void test04476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04476");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min((long) (-9), (long) (short) 10, (long) 35);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-9L) + "'", long3 == (-9L));
    }

    @Test
    public void test04477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04477");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(2L, (-10L));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04478");
        java.math.BigDecimal bigDecimal1 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-99.0f));
        java.math.BigDecimal bigDecimal2 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal1);
        org.junit.Assert.assertNotNull(bigDecimal2);
    }

    @Test
    public void test04479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04479");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((long) 100, 11L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04480");
        long[] longArray6 = new long[] { 2147483647L, '#', (-101), 90, (short) 10, (-2147483648L) };
        long long7 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long8 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long9 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long10 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long11 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long12 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long13 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long14 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long15 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long16 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long17 = org.apache.commons.lang3.math.NumberUtils.max(longArray6);
        long long18 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
        long long19 = org.apache.commons.lang3.math.NumberUtils.min(longArray6);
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
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 2147483647L + "'", long15 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 2147483647L + "'", long16 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 2147483647L + "'", long17 == 2147483647L);
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + (-2147483648L) + "'", long18 == (-2147483648L));
        org.junit.Assert.assertTrue("'" + long19 + "' != '" + (-2147483648L) + "'", long19 == (-2147483648L));
    }

    @Test
    public void test04481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04481");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(99, (-99), 99);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 99 + "'", int3 == 99);
    }

    @Test
    public void test04482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04482");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-1L), (long) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04483");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) (-101L), (float) 1, (-2.0f));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 1.0f + "'", float3 == 1.0f);
    }

    @Test
    public void test04484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04484");
        short short3 = org.apache.commons.lang3.math.NumberUtils.max((short) 1, (short) (byte) 100, (short) 0);
        org.junit.Assert.assertTrue("'" + short3 + "' != '" + (short) 100 + "'", short3 == (short) 100);
    }

    @Test
    public void test04485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04485");
        int int3 = org.apache.commons.lang3.math.NumberUtils.max(90, 9, 32);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 90 + "'", int3 == 90);
    }

    @Test
    public void test04486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04486");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Float) (-90.0f), (-99), roundingMode2);
        java.math.BigDecimal bigDecimal4 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal3);
        org.junit.Assert.assertNotNull(bigDecimal4);
    }

    @Test
    public void test04487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04487");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) '4', (float) (-11), 0.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 52.0f + "'", float3 == 52.0f);
    }

    @Test
    public void test04488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04488");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(10.0f, (float) 90L, (float) 'a');
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 10.0f + "'", float3 == 10.0f);
    }

    @Test
    public void test04489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04489");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min((float) 0, 0.0f, 10.0f);
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 0.0f + "'", float3 == 0.0f);
    }

    @Test
    public void test04490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04490");
        float[] floatArray3 = new float[] { 10L, 100, (short) -1 };
        float float4 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float5 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float6 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        float float7 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float8 = org.apache.commons.lang3.math.NumberUtils.max(floatArray3);
        float float9 = org.apache.commons.lang3.math.NumberUtils.min(floatArray3);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 10.0f, 100.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + float4 + "' != '" + (-1.0f) + "'", float4 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float5 + "' != '" + 100.0f + "'", float5 == 100.0f);
        org.junit.Assert.assertTrue("'" + float6 + "' != '" + (-1.0f) + "'", float6 == (-1.0f));
        org.junit.Assert.assertTrue("'" + float7 + "' != '" + 100.0f + "'", float7 == 100.0f);
        org.junit.Assert.assertTrue("'" + float8 + "' != '" + 100.0f + "'", float8 == 100.0f);
        org.junit.Assert.assertTrue("'" + float9 + "' != '" + (-1.0f) + "'", float9 == (-1.0f));
    }

    @Test
    public void test04491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04491");
        long long3 = org.apache.commons.lang3.math.NumberUtils.max(9L, (long) (-90), 1L);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 9L + "'", long3 == 9L);
    }

    @Test
    public void test04492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04492");
        float float3 = org.apache.commons.lang3.math.NumberUtils.min(99.0f, (float) 32, (float) (-11));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + (-11.0f) + "'", float3 == (-11.0f));
    }

    @Test
    public void test04493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04493");
        float float3 = org.apache.commons.lang3.math.NumberUtils.max((float) 52, (float) (short) 10, (float) (-99));
        org.junit.Assert.assertTrue("'" + float3 + "' != '" + 52.0f + "'", float3 == 52.0f);
    }

    @Test
    public void test04494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04494");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min(11, (int) '#', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04495");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare(99, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04496");
        int int3 = org.apache.commons.lang3.math.NumberUtils.min((-101), (int) (byte) 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-101) + "'", int3 == (-101));
    }

    @Test
    public void test04497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04497");
        double double3 = org.apache.commons.lang3.math.NumberUtils.min((double) 9L, (-100.0d), (double) 9.0f);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + (-100.0d) + "'", double3 == (-100.0d));
    }

    @Test
    public void test04498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04498");
        int int2 = org.apache.commons.lang3.math.NumberUtils.compare((-11L), (long) (-100));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04499");
        java.math.RoundingMode roundingMode2 = null;
        java.math.BigDecimal bigDecimal3 = org.apache.commons.lang3.math.NumberUtils.toScaledBigDecimal((java.lang.Double) 97.0d, 11, roundingMode2);
        org.junit.Assert.assertNotNull(bigDecimal3);
    }

    @Test
    public void test04500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "NumberUtilsRandoopTest8.test04500");
        long long3 = org.apache.commons.lang3.math.NumberUtils.min(2L, (long) 1, (long) (-99));
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-99L) + "'", long3 == (-99L));
    }
}

