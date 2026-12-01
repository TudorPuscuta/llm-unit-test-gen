package org.apache.commons.lang3.time;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DurationUtilsRandoopTest1 {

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
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0501");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test0502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0502");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test0503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0503");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
    }

    @Test
    public void test0504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0504");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0505");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
    }

    @Test
    public void test0506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0506");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35000000L + "'", long4 == 35000000L);
    }

    @Test
    public void test0507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0507");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 100000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0508");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100000L + "'", long6 == 100000L);
    }

    @Test
    public void test0509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0509");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0510");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0511");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 100L + "'", long11 == 100L);
    }

    @Test
    public void test0512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0512");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
    }

    @Test
    public void test0513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0513");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0514");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0515");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0516");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '4');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52000L + "'", long3 == 52000L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0517");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000L + "'", long5 == 52000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0518");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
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
    public void test0519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0519");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0520");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0521");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test0522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0522");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test0523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0523");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0524");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0525");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10000L + "'", long3 == 10000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0526");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 100000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000000L + "'", long3 == 100000000L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test0527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0527");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100000 + "'", int3 == 100000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
    }

    @Test
    public void test0528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0528");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0529");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0530");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 32);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test0531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0531");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0532");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass15 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test0533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0533");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass7 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0534");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
    }

    @Test
    public void test0535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0535");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.lang.Class<?> wildcardClass7 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10L + "'", long6 == 10L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0536");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '4');
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0537");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
    }

    @Test
    public void test0538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0538");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
    }

    @Test
    public void test0539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0539");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0540");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0541");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0542");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0543");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35L + "'", long8 == 35L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35L + "'", long9 == 35L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test0544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0544");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test0545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0545");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
    }

    @Test
    public void test0546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0546");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
    }

    @Test
    public void test0547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0547");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0548");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0549");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0550");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0551");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration((long) 97, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0552");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000000L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0553");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration((long) (-1000), timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0554");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 97L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test0555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0555");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0556");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 35000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
    }

    @Test
    public void test0557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0557");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (-1L));
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0558");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0559");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test0560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0560");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0561");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
    }

    @Test
    public void test0562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0562");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) ' ');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32L + "'", long3 == 32L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 32 + "'", int4 == 32);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0563");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.lang.Class<?> wildcardClass10 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0564");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.lang.Class<?> wildcardClass10 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0565");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0566");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0567");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0568");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0569");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, 35000000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0570");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0571");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0572");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0573");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0574");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test0575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0575");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0576");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1000 + "'", int7 == 1000);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0577");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0578");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.lang.Class<?> wildcardClass10 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0579");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0580");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10L + "'", long5 == 10L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0581");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0582");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0583");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (-1000L));
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0584");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0585");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0586");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0587");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass8 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0588");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass13 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0589");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
    }

    @Test
    public void test0590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0590");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test0591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0591");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test0592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0592");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration((long) 35000000, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0593");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0594");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0595");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration((long) 52000000, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0596");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0597");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0598");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0599");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0600");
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
        int int15 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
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
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test0601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0601");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0602");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0603");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
    }

    @Test
    public void test0604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0604");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
    }

    @Test
    public void test0605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0605");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 1);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0606");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (short) 10);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10000L + "'", long3 == 10000L);
    }

    @Test
    public void test0607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0607");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
    }

    @Test
    public void test0608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0608");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0609");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0610");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0611");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0612");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 35L + "'", long10 == 35L);
    }

    @Test
    public void test0613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0613");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '#');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0614");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0615");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, 35000000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0616");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass7 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0617");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10L + "'", long4 == 10L);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0618");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0619");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0620");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.lang.Class<?> wildcardClass10 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0621");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 35000000);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test0622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0622");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0623");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52000 + "'", int6 == 52000);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 52000L + "'", long7 == 52000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52000 + "'", int8 == 52000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0624");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 1);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0625");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
    }

    @Test
    public void test0626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0626");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0627");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0628");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, (long) 35000000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0629");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.lang.Class<?> wildcardClass6 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0630");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass9 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0631");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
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
    }

    @Test
    public void test0632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0632");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
    }

    @Test
    public void test0633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0633");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 10000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test0634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0634");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.lang.Class<?> wildcardClass9 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0635");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0636");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) -1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass7 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0637");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 10000000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0638");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0639");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 35L + "'", long5 == 35L);
    }

    @Test
    public void test0640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0640");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test0641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0641");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0642");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100000L + "'", long5 == 100000L);
    }

    @Test
    public void test0643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0643");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10L + "'", long6 == 10L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
    }

    @Test
    public void test0644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0644");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.lang.Class<?> wildcardClass9 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0645");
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
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0646");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100000L + "'", long4 == 100000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100000 + "'", int5 == 100000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100000 + "'", int6 == 100000);
    }

    @Test
    public void test0647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0647");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0648");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test0649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0649");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test0650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0650");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0651");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35L + "'", long8 == 35L);
    }

    @Test
    public void test0652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0652");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, (long) (-1000));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0653");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10000000);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0654");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.lang.Class<?> wildcardClass7 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0655");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.lang.Class<?> wildcardClass7 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0656");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0657");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
    }

    @Test
    public void test0658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0658");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0659");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0660");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0661");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration(32L, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0662");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100000L + "'", long5 == 100000L);
    }

    @Test
    public void test0663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0663");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test0664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0664");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000L + "'", long5 == 1000L);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0665");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test0666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0666");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, 97L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0667");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration((long) 1000000, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0668");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test0669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0669");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0670");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.lang.Class<?> wildcardClass11 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0671");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test0672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0672");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass9 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0673");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0674");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0675");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0676");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) -1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1000L) + "'", long7 == (-1000L));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1000) + "'", int8 == (-1000));
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0677");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0678");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0679");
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
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass14 = duration3.getClass();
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
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test0680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0680");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass8 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0681");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0682");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
    }

    @Test
    public void test0683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0683");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1000000 + "'", int7 == 1000000);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0684");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 10000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
    }

    @Test
    public void test0685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0685");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0686");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0687");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 2147483647000L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test0688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0688");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration(1000000L, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0689");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test0690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0690");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
    }

    @Test
    public void test0691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0691");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0692");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0693");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass7 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0694");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0695");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0696");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0697");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35000000L + "'", long4 == 35000000L);
    }

    @Test
    public void test0698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0698");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0699");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0700");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0701");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10L + "'", long5 == 10L);
    }

    @Test
    public void test0702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0702");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0703");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0704");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0705");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0706");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (-1000));
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test0707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0707");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
    }

    @Test
    public void test0708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0708");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 10000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0709");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0710");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000L + "'", long5 == 52000L);
    }

    @Test
    public void test0711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0711");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0712");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000000L + "'", long7 == 1000000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0713");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0714");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test0715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0715");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
    }

    @Test
    public void test0716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0716");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 2147483647000L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test0717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0717");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0718");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0719");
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
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration10);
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
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
    }

    @Test
    public void test0720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0720");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
    }

    @Test
    public void test0721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0721");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0722");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
    }

    @Test
    public void test0723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0723");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test0724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0724");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test0725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0725");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
    }

    @Test
    public void test0726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0726");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1L) + "'", long7 == (-1L));
    }

    @Test
    public void test0727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0727");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0728");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, 10000000000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0729");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test0730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0730");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration(10000000000L, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0731");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0732");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.lang.Class<?> wildcardClass7 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0733");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000L + "'", long5 == 1000L);
    }

    @Test
    public void test0734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0734");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test0735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0735");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.lang.Class<?> wildcardClass10 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0736");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
    }

    @Test
    public void test0737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0737");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0738");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 100L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100000L + "'", long4 == 100000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0739");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0740");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0741");
        java.time.Duration duration0 = null;
        java.time.Duration duration1 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration0);
        int int2 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration1);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration1);
        java.lang.Class<?> wildcardClass5 = duration1.getClass();
        org.junit.Assert.assertNotNull(duration1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0742");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0743");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0744");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test0745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0745");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test0746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0746");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration(52000000L, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0747");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0748");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0749");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0750");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
    }

    @Test
    public void test0751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0751");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, (long) 52000000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0752");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, (long) (-1000));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0753");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0754");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0755");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0756");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration(2147483647L, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0757");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, (long) 35000000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0758");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0759");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35000 + "'", int5 == 35000);
    }

    @Test
    public void test0760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0760");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test0761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0761");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test0762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0762");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.lang.Class<?> wildcardClass6 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0763");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass10 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0764");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        java.lang.Class<?> wildcardClass10 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0765");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0766");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10000000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000000000L + "'", long4 == 10000000000L);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0767");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0768");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0769");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0770");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test0771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0771");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        java.lang.Class<?> wildcardClass11 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0772");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0773");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0774");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 52000L + "'", long7 == 52000L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0775");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, 2147483647000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0776");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
    }

    @Test
    public void test0777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0777");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
    }

    @Test
    public void test0778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0778");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, 10000000000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0779");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
    }

    @Test
    public void test0780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0780");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0781");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0782");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000000L + "'", long7 == 10000000L);
    }

    @Test
    public void test0783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0783");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test0784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0784");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0785");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass8 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0786");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35000 + "'", int5 == 35000);
    }

    @Test
    public void test0787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0787");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass11 = duration10.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0788");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0789");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '4');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0790");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test0791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0791");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0792");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass8 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0793");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + (-1L) + "'", long9 == (-1L));
    }

    @Test
    public void test0794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0794");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0795");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000000L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test0796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0796");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test0797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0797");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0798");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        java.lang.Class<?> wildcardClass10 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0799");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0800");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0801");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0802");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 1000000);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test0803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0803");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0804");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0805");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0806");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35L + "'", long8 == 35L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test0807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0807");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0808");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test0809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0809");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test0810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0810");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.lang.Class<?> wildcardClass6 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0811");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0812");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test0813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0813");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.lang.Class<?> wildcardClass11 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0814");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0815");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0816");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass8 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0817");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
    }

    @Test
    public void test0818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0818");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 100000L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0819");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.lang.Class<?> wildcardClass7 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0820");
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
        int int13 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean14 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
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
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10000 + "'", int13 == 10000);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0821");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
    }

    @Test
    public void test0822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0822");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 97000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0823");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1000 + "'", int6 == 1000);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0824");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, (long) 100000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0825");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 0L + "'", long11 == 0L);
    }

    @Test
    public void test0826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0826");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
    }

    @Test
    public void test0827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0827");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 'a');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0828");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0829");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0830");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
    }

    @Test
    public void test0831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0831");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0832");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
    }

    @Test
    public void test0833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0833");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0834");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0835");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0836");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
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
    public void test0837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0837");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 100L + "'", long10 == 100L);
    }

    @Test
    public void test0838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0838");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 35000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0839");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 52000000L + "'", long4 == 52000000L);
    }

    @Test
    public void test0840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0840");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
    }

    @Test
    public void test0841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0841");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0842");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0843");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test0844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0844");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 32L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0845");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (-1L));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
    }

    @Test
    public void test0846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0846");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, 2147483647000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0847");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35L + "'", long8 == 35L);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0848");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) -1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1000L) + "'", long6 == (-1000L));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0849");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test0850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0850");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, 32000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0851");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
    }

    @Test
    public void test0852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0852");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test0853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0853");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000000 + "'", int4 == 97000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0854");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0855");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass13 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0856");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0857");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0858");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0859");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, (long) 1000000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0860");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0861");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0862");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, 2147483647L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0863");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000000);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000000L + "'", long3 == 1000000L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000000 + "'", int5 == 1000000);
    }

    @Test
    public void test0864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0864");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0865");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
    }

    @Test
    public void test0866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0866");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, (long) 52000000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0867");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test0868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0868");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '4');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0869");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0870");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0871");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0872");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test0873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0873");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0874");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0875");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test0876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0876");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0877");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0878");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test0879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0879");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
    }

    @Test
    public void test0880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0880");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0881");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.lang.Class<?> wildcardClass9 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0882");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, 2147483647L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0883");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
    }

    @Test
    public void test0884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0884");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test0885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0885");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000 + "'", int3 == 10000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test0886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0886");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0887");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0888");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0889");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0890");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0891");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, (long) 35000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0892");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0893");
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
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean14 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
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
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0894");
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
        boolean boolean14 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int15 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10000 + "'", int15 == 10000);
    }

    @Test
    public void test0895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0895");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000000 + "'", int3 == 10000000);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0896");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0897");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0898");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0899");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0900");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0901");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0902");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.lang.Class<?> wildcardClass12 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0903");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0904");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0905");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0906");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0907");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 35L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35L + "'", long4 == 35L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0908");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0909");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0910");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test0911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0911");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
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
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
    }

    @Test
    public void test0912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0912");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0913");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0914");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0915");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0916");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0917");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration10);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test0918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0918");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 32);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0919");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test0920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0920");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10L + "'", long5 == 10L);
    }

    @Test
    public void test0921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0921");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test0922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0922");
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
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test0923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0923");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
    }

    @Test
    public void test0924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0924");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test0925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0925");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.lang.Class<?> wildcardClass10 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0926");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
    }

    @Test
    public void test0927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0927");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0928");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 100000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
    }

    @Test
    public void test0929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0929");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 52000000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52000000 + "'", int4 == 52000000);
    }

    @Test
    public void test0930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0930");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.lang.Class<?> wildcardClass9 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0931");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass7 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0932");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0933");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 100);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0934");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass13 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0935");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
    }

    @Test
    public void test0936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0936");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
    }

    @Test
    public void test0937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0937");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.lang.Class<?> wildcardClass11 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0938");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0939");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test0940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0940");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0941");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0942");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) ' ');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32L + "'", long3 == 32L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 32 + "'", int4 == 32);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0943");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10L + "'", long5 == 10L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test0944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0944");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 100L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100000L + "'", long4 == 100000L);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0945");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 2147483647);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0946");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0947");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test0948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0948");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0949");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
    }

    @Test
    public void test0950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0950");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 52000);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52000L + "'", long3 == 52000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52000 + "'", int4 == 52000);
    }

    @Test
    public void test0951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0951");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test0952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0952");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0953");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test0954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0954");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 100000000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000000000L + "'", long3 == 100000000000L);
    }

    @Test
    public void test0955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0955");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0956");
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
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration13);
        boolean boolean15 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration13);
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
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test0957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0957");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 1000L + "'", long8 == 1000L);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0958");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0959");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test0960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0960");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0961");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0962");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0963");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, 100000000000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0964");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0965");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.lang.Class<?> wildcardClass12 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0966");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
    }

    @Test
    public void test0967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0967");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass10 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0968");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0969");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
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
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
    }

    @Test
    public void test0970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0970");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0971");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test0972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0972");
        java.time.Duration duration0 = null;
        java.time.Duration duration1 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration0);
        int int2 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration1);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration1);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration1);
        java.lang.Class<?> wildcardClass6 = duration1.getClass();
        org.junit.Assert.assertNotNull(duration1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0973");
        java.time.Duration duration0 = null;
        java.time.Duration duration1 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration0);
        int int2 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration1);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration1);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration1);
        org.junit.Assert.assertNotNull(duration1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0974");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0975");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration13);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test0976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0976");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, (long) 1000000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0977");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0978");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 32000L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0979");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass8 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0980");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0981");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        java.lang.Class<?> wildcardClass12 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0982");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass6 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0983");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test0984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0984");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0985");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.lang.Class<?> wildcardClass8 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10L + "'", long7 == 10L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0986");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 'a');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test0987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0987");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0988");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test0989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0989");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 97);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0990");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (-1L));
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1000) + "'", int3 == (-1000));
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0991");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
    }

    @Test
    public void test0992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0992");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.lang.Class<?> wildcardClass11 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0993");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) ' ');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 32L + "'", long4 == 32L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0994");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0995");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0996");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test0997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0997");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test0998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0998");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test0999");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(duration11);
    }

    @Test
    public void test1000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest1.test1000");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000 + "'", int3 == 10000);
    }
}

