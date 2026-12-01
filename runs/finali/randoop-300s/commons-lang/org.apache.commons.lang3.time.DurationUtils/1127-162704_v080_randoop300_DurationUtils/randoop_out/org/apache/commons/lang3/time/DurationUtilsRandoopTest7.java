package org.apache.commons.lang3.time;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DurationUtilsRandoopTest7 {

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
    public void test3501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3501");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test3502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3502");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, (long) 32000000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test3503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3503");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 100L + "'", long14 == 100L);
    }

    @Test
    public void test3504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3504");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3505");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3506");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
    }

    @Test
    public void test3507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3507");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3508");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.lang.Class<?> wildcardClass8 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000000 + "'", int7 == 10000000);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3509");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3510");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test3511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3511");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
    }

    @Test
    public void test3512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3512");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 52000L + "'", long7 == 52000L);
    }

    @Test
    public void test3513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3513");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3514");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test3515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3515");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 100L + "'", long11 == 100L);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 100L + "'", long13 == 100L);
    }

    @Test
    public void test3516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3516");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test3517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3517");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3518");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass6 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3519");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
    }

    @Test
    public void test3520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3520");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test3521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3521");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test3522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3522");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
    }

    @Test
    public void test3523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3523");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100000L + "'", long5 == 100000L);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3524");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test3525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3525");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long15 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration16 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration17 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration16);
        int int18 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration16);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 10000L + "'", long15 == 10000L);
        org.junit.Assert.assertNotNull(duration16);
        org.junit.Assert.assertNotNull(duration17);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10000 + "'", int18 == 10000);
    }

    @Test
    public void test3526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3526");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test3527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3527");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '4');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52000 + "'", int3 == 52000);
    }

    @Test
    public void test3528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3528");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35L + "'", long8 == 35L);
    }

    @Test
    public void test3529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3529");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) ' ');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 32L + "'", long4 == 32L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 32L + "'", long5 == 32L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 32L + "'", long6 == 32L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3530");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test3531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3531");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3532");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test3533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3533");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.lang.Class<?> wildcardClass10 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3534");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35000L + "'", long4 == 35000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3535");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 1L + "'", long8 == 1L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
    }

    @Test
    public void test3536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3536");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3537");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test3538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3538");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1L) + "'", long7 == (-1L));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test3539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3539");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3540");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 32000000L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test3541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3541");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 97);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test3542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3542");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 1000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test3543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3543");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test3544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3544");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 100000);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000000L + "'", long3 == 100000000L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100000000L + "'", long4 == 100000000L);
    }

    @Test
    public void test3545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3545");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3546");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
    }

    @Test
    public void test3547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3547");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test3548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3548");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
    }

    @Test
    public void test3549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3549");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000L + "'", long5 == 1000L);
    }

    @Test
    public void test3550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3550");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test3551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3551");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 0);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test3552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3552");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
    }

    @Test
    public void test3553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3553");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test3554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3554");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 32L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3555");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000000 + "'", int3 == 10000000);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3556");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test3557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3557");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test3558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3558");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3559");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration12);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test3560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3560");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 1000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test3561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3561");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35L + "'", long9 == 35L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 35L + "'", long11 == 35L);
    }

    @Test
    public void test3562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3562");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration12);
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration12);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10000 + "'", int14 == 10000);
    }

    @Test
    public void test3563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3563");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3564");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3565");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
    }

    @Test
    public void test3566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3566");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 97);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97000L + "'", long4 == 97000L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3567");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
    }

    @Test
    public void test3568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3568");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test3569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3569");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3570");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3571");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3572");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3573");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 52000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test3574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3574");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
    }

    @Test
    public void test3575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3575");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000000 + "'", int4 == 97000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test3576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3576");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3577");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35L + "'", long9 == 35L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
    }

    @Test
    public void test3578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3578");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass9 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test3579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3579");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35000 + "'", int6 == 35000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35000 + "'", int8 == 35000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test3580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3580");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int15 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10000 + "'", int14 == 10000);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10000 + "'", int15 == 10000);
    }

    @Test
    public void test3581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3581");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        java.lang.Class<?> wildcardClass11 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test3582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3582");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3583");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 10000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
    }

    @Test
    public void test3584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3584");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35L + "'", long9 == 35L);
    }

    @Test
    public void test3585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3585");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 32);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 32L + "'", long6 == 32L);
    }

    @Test
    public void test3586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3586");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass11 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test3587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3587");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.lang.Class<?> wildcardClass10 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3588");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
    }

    @Test
    public void test3589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3589");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test3590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3590");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 100000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000000L + "'", long3 == 100000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3591");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration((long) 32000000, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test3592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3592");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52000 + "'", int6 == 52000);
    }

    @Test
    public void test3593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3593");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3594");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int15 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long16 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10000 + "'", int15 == 10000);
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 10000L + "'", long16 == 10000L);
    }

    @Test
    public void test3595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3595");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test3596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3596");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration13);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
    }

    @Test
    public void test3597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3597");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
    }

    @Test
    public void test3598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3598");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3599");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass11 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test3600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3600");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass11 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + (-1L) + "'", long9 == (-1L));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test3601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3601");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3602");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3603");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3604");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test3605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3605");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3606");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35000 + "'", int6 == 35000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35000 + "'", int8 == 35000);
    }

    @Test
    public void test3607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3607");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3608");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3609");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3610");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test3611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3611");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3612");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35L + "'", long9 == 35L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3613");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10L + "'", long4 == 10L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3614");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test3615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3615");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration(1000000000L, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test3616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3616");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + (-1L) + "'", long4 == (-1L));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test3617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3617");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
    }

    @Test
    public void test3618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3618");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3619");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration12);
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration12);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10000 + "'", int14 == 10000);
    }

    @Test
    public void test3620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3620");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35L + "'", long9 == 35L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test3621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3621");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 32000000);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test3622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3622");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
    }

    @Test
    public void test3623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3623");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration12);
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration12);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 100 + "'", int14 == 100);
    }

    @Test
    public void test3624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3624");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration11);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test3625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3625");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3626");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test3627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3627");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 32000000);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test3628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3628");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3629");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass6 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3630");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3631");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 35000000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000000L + "'", long3 == 35000000L);
    }

    @Test
    public void test3632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3632");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3633");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 1000L + "'", long8 == 1000L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3634");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test3635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3635");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35000 + "'", int3 == 35000);
    }

    @Test
    public void test3636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3636");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass8 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3637");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10L + "'", long11 == 10L);
    }

    @Test
    public void test3638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3638");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 100000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000000 + "'", int4 == 100000000);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test3639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3639");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test3640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3640");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 32);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32000L + "'", long3 == 32000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32000 + "'", int5 == 32000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 32000L + "'", long7 == 32000L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test3641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3641");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3642");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        java.lang.Class<?> wildcardClass12 = duration11.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test3643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3643");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test3644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3644");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
    }

    @Test
    public void test3645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3645");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        java.time.Duration duration14 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration15 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.lang.Class<?> wildcardClass16 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
        org.junit.Assert.assertNotNull(duration14);
        org.junit.Assert.assertNotNull(duration15);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test3646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3646");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test3647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3647");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52000000 + "'", int5 == 52000000);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test3648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3648");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass6 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3649");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100000L + "'", long7 == 100000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3650");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test3651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3651");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test3652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3652");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
    }

    @Test
    public void test3653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3653");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass6 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3654");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3655");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
    }

    @Test
    public void test3656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3656");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000000);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000000L + "'", long3 == 1000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000000L + "'", long5 == 1000000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3657");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.lang.Class<?> wildcardClass6 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3658");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 'a');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass7 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3659");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass14 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test3660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3660");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass7 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3661");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test3662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3662");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test3663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3663");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3664");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1000 + "'", int7 == 1000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test3665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3665");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35000 + "'", int8 == 35000);
    }

    @Test
    public void test3666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3666");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3667");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration14 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration13);
        long long15 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration13);
        java.time.Duration duration16 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration13);
        int int17 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration16);
        long long18 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration16);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertNotNull(duration14);
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 10000L + "'", long15 == 10000L);
        org.junit.Assert.assertNotNull(duration16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 10000L + "'", long18 == 10000L);
    }

    @Test
    public void test3668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3668");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3669");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration11);
        int int15 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10000 + "'", int15 == 10000);
    }

    @Test
    public void test3670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3670");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
    }

    @Test
    public void test3671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3671");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 97000000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3672");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3673");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35L + "'", long9 == 35L);
    }

    @Test
    public void test3674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3674");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test3675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3675");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 32000000);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test3676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3676");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
    }

    @Test
    public void test3677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3677");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 2147483647);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2147483647 + "'", int3 == 2147483647);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2147483647 + "'", int8 == 2147483647);
    }

    @Test
    public void test3678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3678");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3679");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) -1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3680");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3681");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test3682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3682");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3683");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.lang.Class<?> wildcardClass8 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3684");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass7 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3685");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration10);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        int int13 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
    }

    @Test
    public void test3686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3686");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 97000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2147483647 + "'", int3 == 2147483647);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2147483647 + "'", int4 == 2147483647);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3687");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 10000000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3688");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35000 + "'", int11 == 35000);
    }

    @Test
    public void test3689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3689");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration12);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test3690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3690");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3691");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000L + "'", long5 == 52000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3692");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10L + "'", long5 == 10L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10L + "'", long7 == 10L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3693");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
    }

    @Test
    public void test3694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3694");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test3695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3695");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration12);
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration12);
        int int15 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration12);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test3696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3696");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35000L + "'", long4 == 35000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3697");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52000 + "'", int6 == 52000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52000 + "'", int7 == 52000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3698");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass8 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3699");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1000) + "'", int4 == (-1000));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1000) + "'", int5 == (-1000));
    }

    @Test
    public void test3700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3700");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration14 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration15 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration14);
        int int16 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration15);
        int int17 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration15);
        int int18 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration15);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(duration14);
        org.junit.Assert.assertNotNull(duration15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10000 + "'", int16 == 10000);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10000 + "'", int18 == 10000);
    }

    @Test
    public void test3701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3701");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97000 + "'", int3 == 97000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97000 + "'", int5 == 97000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 97000L + "'", long6 == 97000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3702");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test3703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3703");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test3704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3704");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 100000000000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000000000L + "'", long3 == 100000000000L);
    }

    @Test
    public void test3705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3705");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test3706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3706");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3707");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 35000000000000L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test3708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3708");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test3709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3709");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3710");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3711");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test3712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3712");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
    }

    @Test
    public void test3713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3713");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test3714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3714");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10000L + "'", long3 == 10000L);
    }

    @Test
    public void test3715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3715");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.lang.Class<?> wildcardClass9 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test3716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3716");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3717");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
    }

    @Test
    public void test3718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3718");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 0L + "'", long10 == 0L);
    }

    @Test
    public void test3719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3719");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52000 + "'", int6 == 52000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52000 + "'", int7 == 52000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52000 + "'", int10 == 52000);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52000 + "'", int11 == 52000);
    }

    @Test
    public void test3720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3720");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        java.lang.Class<?> wildcardClass10 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35000 + "'", int6 == 35000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3721");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000000L + "'", long5 == 52000000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3722");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3723");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1000 + "'", int10 == 1000);
    }

    @Test
    public void test3724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3724");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
    }

    @Test
    public void test3725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3725");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test3726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3726");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3727");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test3728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3728");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test3729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3729");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test3730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3730");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test3731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3731");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 32000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32000 + "'", int3 == 32000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 32000 + "'", int4 == 32000);
    }

    @Test
    public void test3732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3732");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
    }

    @Test
    public void test3733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3733");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test3734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3734");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test3735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3735");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 10);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test3736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3736");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test3737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3737");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test3738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3738");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100000 + "'", int5 == 100000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100000 + "'", int7 == 100000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100000 + "'", int8 == 100000);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test3739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3739");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test3740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3740");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test3741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3741");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000000 + "'", int3 == 10000000);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3742");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3743");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 0L + "'", long10 == 0L);
    }

    @Test
    public void test3744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3744");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3745");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        java.lang.Class<?> wildcardClass11 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test3746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3746");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
    }

    @Test
    public void test3747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3747");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test3748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3748");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration10);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test3749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3749");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52000000 + "'", int4 == 52000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52000000 + "'", int5 == 52000000);
    }

    @Test
    public void test3750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3750");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3751");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 1000000000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test3752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3752");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3753");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
    }

    @Test
    public void test3754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3754");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 35L + "'", long5 == 35L);
    }

    @Test
    public void test3755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3755");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test3756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3756");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3757");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test3758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3758");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35000 + "'", int5 == 35000);
    }

    @Test
    public void test3759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3759");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test3760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3760");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3761");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test3762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3762");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 97L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 97L + "'", long6 == 97L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3763");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test3764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3764");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 1000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test3765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3765");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass11 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test3766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3766");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 97000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97000 + "'", int3 == 97000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97000L + "'", long4 == 97000L);
    }

    @Test
    public void test3767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3767");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1000 + "'", int7 == 1000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1000 + "'", int8 == 1000);
    }

    @Test
    public void test3768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3768");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1L) + "'", long7 == (-1L));
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + (-1L) + "'", long10 == (-1L));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3769");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3770");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3771");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass10 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3772");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 97000);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 97000000L + "'", long5 == 97000000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3773");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3774");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 52000L + "'", long9 == 52000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3775");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3776");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3777");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 35L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35L + "'", long4 == 35L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
    }

    @Test
    public void test3778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3778");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test3779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3779");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '4');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52000L + "'", long3 == 52000L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 52000L + "'", long7 == 52000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3780");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 35L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test3781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3781");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 0L + "'", long10 == 0L);
    }

    @Test
    public void test3782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3782");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test3783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3783");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test3784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3784");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000L + "'", long5 == 52000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 52000L + "'", long10 == 52000L);
    }

    @Test
    public void test3785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3785");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
    }

    @Test
    public void test3786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3786");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
    }

    @Test
    public void test3787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3787");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
    }

    @Test
    public void test3788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3788");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass7 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97000 + "'", int3 == 97000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3789");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100000 + "'", int5 == 100000);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3790");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100000L + "'", long5 == 100000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3791");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3792");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 32000000);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test3793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3793");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 100L + "'", long12 == 100L);
    }

    @Test
    public void test3794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3794");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10L + "'", long5 == 10L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10L + "'", long7 == 10L);
    }

    @Test
    public void test3795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3795");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test3796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3796");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000L + "'", long5 == 1000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3797");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test3798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3798");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
    }

    @Test
    public void test3799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3799");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test3800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3800");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 97L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 97L + "'", long6 == 97L);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3801");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
    }

    @Test
    public void test3802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3802");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 32000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 32000000L + "'", long6 == 32000000L);
    }

    @Test
    public void test3803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3803");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3804");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3805");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35000L + "'", long8 == 35000L);
    }

    @Test
    public void test3806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3806");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3807");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3808");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) -1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test3809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3809");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test3810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3810");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10L + "'", long4 == 10L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3811");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test3812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3812");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3813");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test3814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3814");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration12);
        java.time.Duration duration14 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration12);
        int int15 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration14);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
        org.junit.Assert.assertNotNull(duration14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test3815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3815");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
    }

    @Test
    public void test3816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3816");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (-1L));
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + (-1000L) + "'", long4 == (-1000L));
    }

    @Test
    public void test3817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3817");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration10);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration10);
        boolean boolean14 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test3818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3818");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test3819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3819");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (short) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3820");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.lang.Class<?> wildcardClass9 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test3821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3821");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3822");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3823");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3824");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
    }

    @Test
    public void test3825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3825");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3826");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3827");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 10);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test3828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3828");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1000 + "'", int7 == 1000);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3829");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.lang.Class<?> wildcardClass6 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3830");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) -1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3831");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test3832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3832");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
    }

    @Test
    public void test3833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3833");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000L + "'", long5 == 1000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3834");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test3835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3835");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.lang.Class<?> wildcardClass10 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3836");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test3837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3837");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3838");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test3839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3839");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52000 + "'", int6 == 52000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3840");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 35L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3841");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.lang.Class<?> wildcardClass8 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3842");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 0);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test3843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3843");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35L + "'", long4 == 35L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
    }

    @Test
    public void test3844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3844");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test3845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3845");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, 1000000000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test3846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3846");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
    }

    @Test
    public void test3847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3847");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3848");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 1000000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3849");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test3850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3850");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3851");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass8 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3852");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3853");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test3854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3854");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, (long) 32000000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test3855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3855");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test3856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3856");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10000 + "'", int14 == 10000);
    }

    @Test
    public void test3857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3857");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test3858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3858");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + (-1L) + "'", long4 == (-1L));
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1L) + "'", long7 == (-1L));
    }

    @Test
    public void test3859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3859");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3860");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test3861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3861");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test3862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3862");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
    }

    @Test
    public void test3863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3863");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3864");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3865");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3866");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 1000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3867");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 1000L + "'", long8 == 1000L);
    }

    @Test
    public void test3868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3868");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(duration12);
    }

    @Test
    public void test3869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3869");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.lang.Class<?> wildcardClass11 = duration10.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35L + "'", long8 == 35L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test3870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3870");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.lang.Class<?> wildcardClass10 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3871");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test3872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3872");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration14 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration15 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10000 + "'", int13 == 10000);
        org.junit.Assert.assertNotNull(duration14);
        org.junit.Assert.assertNotNull(duration15);
    }

    @Test
    public void test3873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3873");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test3874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3874");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3875");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100000 + "'", int6 == 100000);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3876");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3877");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test3878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3878");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3879");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10000L + "'", long3 == 10000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test3880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3880");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3881");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
    }

    @Test
    public void test3882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3882");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1L + "'", long7 == 1L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
    }

    @Test
    public void test3883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3883");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000000L + "'", long7 == 1000000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1000000 + "'", int8 == 1000000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3884");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test3885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3885");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 97);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3886");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test3887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3887");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (-1L));
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + (-1L) + "'", long9 == (-1L));
    }

    @Test
    public void test3888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3888");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
    }

    @Test
    public void test3889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3889");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test3890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3890");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test3891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3891");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3892");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3893");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test3894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3894");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 97000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test3895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3895");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test3896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3896");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3897");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 97);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test3898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3898");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
    }

    @Test
    public void test3899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3899");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.lang.Class<?> wildcardClass13 = duration12.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 100L + "'", long10 == 100L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test3900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3900");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35L + "'", long9 == 35L);
    }

    @Test
    public void test3901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3901");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test3902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3902");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000000 + "'", int4 == 1000000);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test3903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3903");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 97000000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97000000000L + "'", long4 == 97000000000L);
    }

    @Test
    public void test3904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3904");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test3905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3905");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3906");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test3907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3907");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
    }

    @Test
    public void test3908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3908");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3909");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
    }

    @Test
    public void test3910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3910");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000000 + "'", int5 == 10000000);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3911");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test3912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3912");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass12 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 1L + "'", long8 == 1L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test3913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3913");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (-1L));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + (-1000L) + "'", long4 == (-1000L));
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test3914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3914");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3915");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test3916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3916");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (-1L));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + (-1L) + "'", long4 == (-1L));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test3917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3917");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test3918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3918");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test3919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3919");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 2147483647);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 2147483647000L + "'", long4 == 2147483647000L);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test3920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3920");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
    }

    @Test
    public void test3921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3921");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3922");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52000 + "'", int6 == 52000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52000 + "'", int7 == 52000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52000 + "'", int11 == 52000);
        org.junit.Assert.assertNotNull(duration12);
    }

    @Test
    public void test3923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3923");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 10000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
    }

    @Test
    public void test3924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3924");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3925");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass12 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test3926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3926");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.time.Duration duration15 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        long long16 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration15);
        int int17 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration15);
        boolean boolean18 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration15);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10000 + "'", int14 == 10000);
        org.junit.Assert.assertNotNull(duration15);
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 10000L + "'", long16 == 10000L);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test3927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3927");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 100000000000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test3928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3928");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 0L + "'", long11 == 0L);
    }

    @Test
    public void test3929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3929");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3930");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test3931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3931");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 97000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3932");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3933");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test3934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3934");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test3935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3935");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
    }

    @Test
    public void test3936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3936");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3937");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52000000 + "'", int4 == 52000000);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000000L + "'", long5 == 52000000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 52000000L + "'", long6 == 52000000L);
    }

    @Test
    public void test3938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3938");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3939");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test3940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3940");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3941");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test3942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3942");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test3943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3943");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass8 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3944");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1000 + "'", int8 == 1000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3945");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 97);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 97L + "'", long5 == 97L);
    }

    @Test
    public void test3946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3946");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3947");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 35000L + "'", long5 == 35000L);
    }

    @Test
    public void test3948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3948");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3949");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3950");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test3951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3951");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3952");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3953");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35000 + "'", int6 == 35000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3954");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3955");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 35000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35000000 + "'", int5 == 35000000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35000000 + "'", int6 == 35000000);
    }

    @Test
    public void test3956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3956");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test3957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3957");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test3958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3958");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3959");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test3960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3960");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test3961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3961");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
    }

    @Test
    public void test3962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3962");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 35000L + "'", long5 == 35000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3963");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
    }

    @Test
    public void test3964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3964");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
    }

    @Test
    public void test3965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3965");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 32);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 32 + "'", int4 == 32);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test3966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3966");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000000L + "'", long5 == 10000000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000000 + "'", int8 == 10000000);
    }

    @Test
    public void test3967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3967");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test3968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3968");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3969");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test3970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3970");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 'a');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3971");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3972");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
    }

    @Test
    public void test3973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3973");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 97000000000L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test3974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3974");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3975");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52000000 + "'", int4 == 52000000);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000000L + "'", long5 == 52000000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3976");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 100000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3977");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3978");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test3979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3979");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3980");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000000 + "'", int4 == 97000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 97000000L + "'", long6 == 97000000L);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 97000000L + "'", long8 == 97000000L);
    }

    @Test
    public void test3981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3981");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test3982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3982");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1000 + "'", int8 == 1000);
    }

    @Test
    public void test3983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3983");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (-1L));
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
    }

    @Test
    public void test3984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3984");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
    }

    @Test
    public void test3985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3985");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3986");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test3987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3987");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3988");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        java.lang.Class<?> wildcardClass10 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3989");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass10 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3990");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 10000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
    }

    @Test
    public void test3991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3991");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35L + "'", long8 == 35L);
    }

    @Test
    public void test3992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3992");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10000 + "'", int13 == 10000);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
    }

    @Test
    public void test3993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3993");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10L + "'", long4 == 10L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test3994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3994");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3995");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test3996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3996");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test3997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3997");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
    }

    @Test
    public void test3998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3998");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration(97000000000L, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test3999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test3999");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
    }

    @Test
    public void test4000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest7.test4000");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) -1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1000L) + "'", long6 == (-1000L));
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1000L) + "'", long7 == (-1000L));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }
}

